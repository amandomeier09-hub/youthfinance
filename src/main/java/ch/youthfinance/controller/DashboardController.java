package ch.youthfinance.controller;

import ch.youthfinance.Navigator;
import ch.youthfinance.Navigator.View;
import ch.youthfinance.data.DemoData;
import ch.youthfinance.model.Sparziel;
import ch.youthfinance.ui.TransaktionRow;
import ch.youthfinance.util.Fmt;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.ProgressBar;
import javafx.scene.layout.VBox;

public class DashboardController {

    private final DemoData data = DemoData.get();

    @FXML
    private Label lblGruss;
    @FXML
    private Label lblVerfuegbar;
    @FXML
    private VBox cardSparziel;
    @FXML
    private Label lblSparzielName;
    @FXML
    private Label lblSparzielZiel;
    @FXML
    private Label lblSparzielGespart;
    @FXML
    private ProgressBar pbSparziel;
    @FXML
    private VBox boxTransaktionen;

    @FXML
    private void initialize() {
        lblGruss.setText("Guten Tag " + data.getBenutzer());
        lblVerfuegbar.setText(Fmt.chf(data.getRestbudget()));

        // Erstes Sparziel als Vorschau
        data.getSparziele().stream().findFirst().ifPresentOrElse(this::zeigeSparziel, () -> {
            cardSparziel.setVisible(false);
            cardSparziel.setManaged(false);
        });

        // Die zwei neusten Transaktionen
        boxTransaktionen.getChildren().setAll(
                data.getTransaktionen().stream().limit(2).map(TransaktionRow::create).toList());
    }

    private void zeigeSparziel(Sparziel z) {
        lblSparzielName.setText(z.name());
        lblSparzielZiel.setText("Ziel: " + Fmt.chf(z.zielbetrag()));
        lblSparzielGespart.setText("Bereits gespart: " + Fmt.chf(z.gespart()));
        pbSparziel.setProgress(z.fortschritt());
    }

    @FXML
    private void onProfil() {
        // Profil ist nicht Teil der Aufgabe (Platzhalter)
    }

    @FXML
    private void onSparzieleAnsehen() {
        Navigator.show(View.SPARZIELE);
    }

    @FXML
    private void onAlleTransaktionen() {
        Navigator.show(View.AUSGABEN);
    }
}
