package ch.youthfinance;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

/** Lädt die Hauptansicht (Navigationsleiste + wechselnder Inhalt). */
public class YouthFinanceApplication extends Application {
    @Override
    public void start(Stage stage) throws IOException {
        FXMLLoader loader = new FXMLLoader(YouthFinanceApplication.class.getResource("main-view.fxml"));
        Scene scene = new Scene(loader.load(), 390, 844);
        stage.setTitle("YouthFinance");
        stage.setMinWidth(360);
        stage.setMinHeight(560);
        stage.setScene(scene);
        stage.show();
    }
}
