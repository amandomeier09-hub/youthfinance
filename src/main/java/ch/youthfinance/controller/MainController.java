package ch.youthfinance.controller;

import ch.youthfinance.Navigator;
import ch.youthfinance.Navigator.View;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.layout.BorderPane;

/** Rahmen der App: untere Navigationsleiste, markiert die aktive Seite. */
public class MainController {

    @FXML
    private BorderPane root;
    @FXML
    private Button btnDashboard;
    @FXML
    private Button btnAusgaben;
    @FXML
    private Button btnSparziele;

    @FXML
    private void initialize() {
        Navigator.init(root);
        Navigator.aktuellProperty().addListener((obs, alt, neu) -> markiereAktiv(neu));
        Navigator.show(View.DASHBOARD);
    }

    @FXML
    private void onDashboard() {
        Navigator.show(View.DASHBOARD);
    }

    @FXML
    private void onAusgaben() {
        Navigator.show(View.AUSGABEN);
    }

    @FXML
    private void onSparziele() {
        Navigator.show(View.SPARZIELE);
    }

    private void markiereAktiv(View aktiv) {
        setAktiv(btnDashboard, aktiv == View.DASHBOARD);
        setAktiv(btnAusgaben, aktiv == View.AUSGABEN);
        setAktiv(btnSparziele, aktiv == View.SPARZIELE);
    }

    private void setAktiv(Button button, boolean aktiv) {
        button.getStyleClass().remove("nav-button-active");
        if (aktiv) {
            button.getStyleClass().add("nav-button-active");
        }
    }
}
