package ch.youthfinance.controller;

import ch.youthfinance.data.DemoData;
import ch.youthfinance.model.Sparziel;
import ch.youthfinance.ui.Icon;
import ch.youthfinance.util.Fmt;
import javafx.collections.ListChangeListener;
import javafx.fxml.FXML;
import javafx.geometry.Pos;
import javafx.scene.Node;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.ProgressBar;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.TextField;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.VBox;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.Locale;
import java.util.Optional;

public class SparzieleController {

    private final DemoData data = DemoData.get();
    private Sparziel inBearbeitung;

    @FXML
    private ScrollPane scroll;
    @FXML
    private VBox boxZiele;
    @FXML
    private Label lblFormTitel;
    @FXML
    private Label lblMeldung;
    @FXML
    private TextField tfName;
    @FXML
    private TextField tfZielbetrag;
    @FXML
    private TextField tfZieldatum;
    @FXML
    private TextField tfSparbetrag;
    @FXML
    private ComboBox<String> cbKategorie;

    @FXML
    private void initialize() {
        cbKategorie.getItems().setAll(data.getSparzielKategorien());
        lblMeldung.managedProperty().bind(lblMeldung.visibleProperty());

        // Monatlicher Sparbetrag wird automatisch aus Zielbetrag und Zieldatum berechnet
        tfZielbetrag.textProperty().addListener((obs, alt, neu) -> berechneSparrate());
        tfZieldatum.textProperty().addListener((obs, alt, neu) -> berechneSparrate());

        // Die Liste wird bei jeder Änderung der Daten neu aufgebaut
        data.getSparziele().addListener((ListChangeListener<Sparziel>) change -> zieleAnzeigen());
        zieleAnzeigen();
    }

    // ---------- Liste der bestehenden Sparziele ----------

    private void zieleAnzeigen() {
        boxZiele.getChildren().setAll(data.getSparziele().stream().map(this::erstelleKarte).toList());
    }

    private Node erstelleKarte(Sparziel z) {
        Label name = new Label(z.name());
        name.getStyleClass().add("card-label-bold");

        Button bearbeiten = new Button("Bearbeiten", new Icon("edit"));
        bearbeiten.getStyleClass().addAll("btn-outline", "btn-small");
        bearbeiten.setOnAction(e -> bearbeiteZiel(z));

        Region abstand = new Region();
        HBox.setHgrow(abstand, Priority.ALWAYS);
        HBox kopf = new HBox(name, abstand, bearbeiten);
        kopf.setAlignment(Pos.CENTER_LEFT);

        Label ziel = new Label("Ziel: " + Fmt.chf(z.zielbetrag()));
        ziel.getStyleClass().add("big-amount");
        Label gespart = new Label("Aktuell gespart: " + Fmt.rappen(z.gespart()));
        ProgressBar balken = new ProgressBar(z.fortschritt());
        balken.setMaxWidth(Double.MAX_VALUE);
        Label datum = new Label("Zieldatum: " + Fmt.datum(z.zieldatum()));

        VBox karte = new VBox(8, kopf, ziel, gespart, balken, datum);
        karte.getStyleClass().add("card");
        return karte;
    }

    // ---------- Formular ----------

    private void bearbeiteZiel(Sparziel z) {
        inBearbeitung = z;
        lblFormTitel.setText("Sparziel bearbeiten");
        tfName.setText(z.name());
        tfZielbetrag.setText(String.format(Locale.ROOT, "%.2f", z.zielbetrag()));
        tfZieldatum.setText(Fmt.datum(z.zieldatum()));
        tfSparbetrag.setText(String.format(Locale.ROOT, "%.2f", z.sparrate()));
        cbKategorie.setValue(z.kategorie());
        lblMeldung.setVisible(false);
        scroll.setVvalue(1.0);
    }

    private void berechneSparrate() {
        Optional<Double> ziel = Fmt.parseBetrag(tfZielbetrag.getText());
        Optional<LocalDate> datum = Fmt.parseDatum(tfZieldatum.getText());
        if (ziel.isPresent() && datum.isPresent()) {
            tfSparbetrag.setText(String.format(Locale.ROOT, "%.2f", rate(ziel.get(), datum.get())));
        }
    }

    private double rate(double ziel, LocalDate datum) {
        double gespart = inBearbeitung == null ? 0 : inBearbeitung.gespart();
        long monate = Math.max(1, ChronoUnit.MONTHS.between(
                LocalDate.now().withDayOfMonth(1), datum.withDayOfMonth(1)));
        return Math.max(0, ziel - gespart) / monate;
    }

    @FXML
    private void onSpeichern() {
        String name = tfName.getText() == null ? "" : tfName.getText().trim();
        Optional<Double> ziel = Fmt.parseBetrag(tfZielbetrag.getText());
        Optional<LocalDate> datum = Fmt.parseDatum(tfZieldatum.getText());

        if (name.isEmpty()) {
            zeigeMeldung("Bitte einen Namen eingeben.", false);
            return;
        }
        if (ziel.isEmpty() || ziel.get() <= 0) {
            zeigeMeldung("Bitte einen Zielbetrag grösser als 0 eingeben.", false);
            return;
        }
        if (datum.isEmpty() || !datum.get().isAfter(LocalDate.now())) {
            zeigeMeldung("Bitte ein Zieldatum in der Zukunft eingeben (TT.MM.JJJJ).", false);
            return;
        }

        double gespart = inBearbeitung == null ? 0 : inBearbeitung.gespart();
        double sparrate = Fmt.parseBetrag(tfSparbetrag.getText()).orElse(rate(ziel.get(), datum.get()));
        String kategorie = cbKategorie.getValue() == null ? "Sonstiges" : cbKategorie.getValue();
        Sparziel neu = new Sparziel(name, ziel.get(), gespart, datum.get(), kategorie, sparrate);

        if (inBearbeitung != null) {
            data.getSparziele().set(data.getSparziele().indexOf(inBearbeitung), neu);
        } else {
            data.getSparziele().add(neu);
        }
        formularLeeren();
        zeigeMeldung("Sparziel «" + name + "» wurde gespeichert.", true);
    }

    @FXML
    private void onAbbrechen() {
        formularLeeren();
    }

    private void formularLeeren() {
        inBearbeitung = null;
        lblFormTitel.setText("Neues Sparziel erfassen");
        tfName.clear();
        tfZielbetrag.clear();
        tfZieldatum.clear();
        tfSparbetrag.clear();
        cbKategorie.setValue(null);
        lblMeldung.setVisible(false);
    }

    private void zeigeMeldung(String text, boolean ok) {
        lblMeldung.setText(text);
        lblMeldung.getStyleClass().removeAll("msg-ok", "msg-error");
        lblMeldung.getStyleClass().add(ok ? "msg-ok" : "msg-error");
        lblMeldung.setVisible(true);
    }

    @FXML
    private void onProfil() {
        // Platzhalter
    }
}
