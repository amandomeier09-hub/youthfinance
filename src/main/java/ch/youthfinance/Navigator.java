package ch.youthfinance;

import javafx.beans.property.ObjectProperty;
import javafx.beans.property.SimpleObjectProperty;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.layout.BorderPane;

import java.io.IOException;
import java.io.UncheckedIOException;

/**
 * Zentrale Navigation: ersetzt nur den center-Bereich des BorderPane.
 * Die untere Navigationsleiste bleibt dadurch immer stehen.
 */
public final class Navigator {

    public enum View {
        DASHBOARD("dashboard-view.fxml"),
        AUSGABEN("ausgaben-view.fxml"),
        SPARZIELE("sparziele-view.fxml");

        private final String datei;

        View(String datei) {
            this.datei = datei;
        }
    }

    private static BorderPane host;
    private static final ObjectProperty<View> aktuell = new SimpleObjectProperty<>();

    private Navigator() {
    }

    public static void init(BorderPane root) {
        host = root;
    }

    public static ObjectProperty<View> aktuellProperty() {
        return aktuell;
    }

    public static void show(View view) {
        try {
            Parent inhalt = FXMLLoader.load(Navigator.class.getResource(view.datei));
            host.setCenter(inhalt);
            aktuell.set(view);
        } catch (IOException e) {
            throw new UncheckedIOException("View konnte nicht geladen werden: " + view, e);
        }
    }
}
