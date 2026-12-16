package ch.youthfinance.controller;

import ch.youthfinance.data.DemoData;
import ch.youthfinance.model.Transaktion;
import ch.youthfinance.ui.Icon;
import ch.youthfinance.ui.TransaktionRow;
import ch.youthfinance.util.Fmt;
import javafx.collections.transformation.FilteredList;
import javafx.fxml.FXML;
import javafx.scene.chart.BarChart;
import javafx.scene.chart.XYChart;
import javafx.scene.control.Label;
import javafx.scene.control.ListCell;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;

import java.util.LinkedHashMap;
import java.util.Map;

public class AusgabenController {

    private static final String ALLE = "Alle Kategorien";

    private final DemoData data = DemoData.get();
    private final FilteredList<Transaktion> gefiltert = new FilteredList<>(data.getTransaktionen());

    @FXML
    private Label lblGesamt;
    @FXML
    private Label lblZeitraum;
    @FXML
    private Label lblEinnahmen;
    @FXML
    private Label lblRestbudget;
    @FXML
    private TextField tfSuche;
    @FXML
    private ComboBox<String> cbKategorie;
    @FXML
    private VBox boxTransaktionen;
    @FXML
    private BarChart<String, Number> chart;

    @FXML
    private void initialize() {
        lblGesamt.setText(Fmt.rappen(data.getAusgaben()));
        lblZeitraum.setText("ZEITRAUM: " + data.getZeitraum());
        lblEinnahmen.setText(Fmt.zahl(data.getEinnahmen()));
        lblRestbudget.setText(Fmt.rappen(data.getRestbudget()));

        // Kategorie-Auswahl dynamisch aus den Daten
        cbKategorie.getItems().add(ALLE);
        cbKategorie.getItems().addAll(data.getAusgabenKategorien());
        cbKategorie.setButtonCell(new ListCell<>() {
            @Override
            protected void updateItem(String item, boolean empty) {
                super.updateItem(item, empty);
                if (empty || item == null) {
                    setText(null);
                    setGraphic(null);
                } else {
                    setText("Kategorie: " + (ALLE.equals(item) ? "alle Kategorien" : item));
                    setGraphic(new Icon("filter"));
                }
            }
        });
        cbKategorie.setValue(ALLE);

        tfSuche.textProperty().addListener((obs, alt, neu) -> filterAnwenden());
        cbKategorie.valueProperty().addListener((obs, alt, neu) -> filterAnwenden());
        anzeigen();
    }

    private void filterAnwenden() {
        String suche = tfSuche.getText() == null ? "" : tfSuche.getText().trim().toLowerCase();
        String kategorie = cbKategorie.getValue();
        gefiltert.setPredicate(t ->
                (kategorie == null || ALLE.equals(kategorie) || t.kategorie().equals(kategorie))
                        && (suche.isEmpty()
                        || t.name().toLowerCase().contains(suche)
                        || t.kategorie().toLowerCase().contains(suche)));
        anzeigen();
    }

    /** Baut Liste und Diagramm aus den (gefilterten) Daten neu auf. */
    private void anzeigen() {
        if (gefiltert.isEmpty()) {
            Label leer = new Label("Keine Buchungen gefunden");
            leer.getStyleClass().add("muted");
            boxTransaktionen.getChildren().setAll(leer);
        } else {
            boxTransaktionen.getChildren().setAll(gefiltert.stream().map(TransaktionRow::create).toList());
        }

        Map<String, Double> proKategorie = new LinkedHashMap<>();
        gefiltert.stream().filter(Transaktion::istAusgabe)
                .forEach(t -> proKategorie.merge(t.kategorie(), -t.betrag(), Double::sum));
        XYChart.Series<String, Number> serie = new XYChart.Series<>();
        proKategorie.forEach((kategorie, summe) -> serie.getData().add(new XYChart.Data<>(kategorie, summe)));
        chart.getData().setAll(serie);
    }

    @FXML
    private void onProfil() {
        // Platzhalter
    }

    @FXML
    private void onZeitraum() {
        // Zeitraum-Auswahl ist nicht Teil der Aufgabe (Platzhalter)
    }
}
