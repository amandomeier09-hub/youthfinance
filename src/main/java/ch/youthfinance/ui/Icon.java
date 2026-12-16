package ch.youthfinance.ui;

import javafx.beans.property.DoubleProperty;
import javafx.beans.property.SimpleDoubleProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;
import javafx.scene.layout.Region;
import javafx.scene.shape.SVGPath;

import java.util.Map;

/**
 * Kleines Vektor-Icon (SVG-Pfad als Shape einer Region).
 * Die Farbe wird per CSS über -fx-background-color gesetzt, in FXML nutzbar: &lt;Icon name="home"/&gt;
 */
public class Icon extends Region {

    private static final Map<String, String> PFADE = Map.ofEntries(
            Map.entry("home", "M10 20v-6h4v6h5v-8h3L12 3 2 12h3v8z"),
            Map.entry("list", "M3 13h2v-2H3v2zm0 4h2v-2H3v2zm0-8h2V7H3v2zm4 4h14v-2H7v2zm0 4h14v-2H7v2zM7 7v2h14V7H7z"),
            Map.entry("target", "M12 8c-2.21 0-4 1.79-4 4s1.79 4 4 4 4-1.79 4-4-1.79-4-4-4zm8.94 3A8.994 8.994 0 0 0 13 3.06V1h-2v2.06A8.994 8.994 0 0 0 3.06 11H1v2h2.06A8.994 8.994 0 0 0 11 20.94V23h2v-2.06A8.994 8.994 0 0 0 20.94 13H23v-2h-2.06zM12 19c-3.87 0-7-3.13-7-7s3.13-7 7-7 7 3.13 7 7-3.13 7-7 7z"),
            Map.entry("edit", "M3 17.25V21h3.75L17.81 9.94l-3.75-3.75L3 17.25zM20.71 7.04a.9959.9959 0 0 0 0-1.41l-2.34-2.34a.9959.9959 0 0 0-1.41 0l-1.83 1.83 3.75 3.75 1.83-1.83z"),
            Map.entry("person", "M12 12c2.21 0 4-1.79 4-4s-1.79-4-4-4-4 1.79-4 4 1.79 4 4 4zm0 2c-2.67 0-8 1.34-8 4v2h16v-2c0-2.66-5.33-4-8-4z"),
            Map.entry("search", "M15.5 14h-.79l-.28-.27A6.471 6.471 0 0 0 16 9.5 6.5 6.5 0 1 0 9.5 16c1.61 0 3.09-.59 4.23-1.57l.27.28v.79l5 4.99L20.49 19l-4.99-5zm-6 0C7.01 14 5 11.99 5 9.5S7.01 5 9.5 5 14 7.01 14 9.5 11.99 14 9.5 14z"),
            Map.entry("calendar", "M19 4h-1V2h-2v2H8V2H6v2H5a2 2 0 0 0-2 2v14a2 2 0 0 0 2 2h14a2 2 0 0 0 2-2V6a2 2 0 0 0-2-2zm0 16H5V10h14v10zm0-12H5V6h14v2z"),
            Map.entry("filter", "M10 18h4v-2h-4v2zM3 6v2h18V6H3zm3 7h12v-2H6v2z"),
            Map.entry("arrow", "M12 4l-1.41 1.41L16.17 11H4v2h12.17l-5.58 5.59L12 20l8-8z"),
            Map.entry("check", "M9 16.17L4.83 12l-1.42 1.41L9 19 21 7l-1.41-1.41z"),
            Map.entry("close", "M19 6.41L17.59 5 12 10.59 6.41 5 5 6.41 10.59 12 5 17.59 6.41 19 12 13.41 17.59 19 19 17.59 13.41 12z")
    );

    private final StringProperty name = new SimpleStringProperty(this, "name");
    private final DoubleProperty size = new SimpleDoubleProperty(this, "size", 18);

    public Icon() {
        getStyleClass().add("icon");
        setMouseTransparent(true);
        name.addListener((o, alt, neu) -> aktualisieren());
        size.addListener((o, alt, neu) -> aktualisieren());
    }

    public Icon(String name) {
        this();
        setName(name);
    }

    private void aktualisieren() {
        String pfad = PFADE.get(getName());
        if (pfad == null) {
            return;
        }
        SVGPath form = new SVGPath();
        form.setContent(pfad);
        setShape(form);
        double s = getSize();
        setMinSize(s, s);
        setPrefSize(s, s);
        setMaxSize(s, s);
    }

    public String getName() {
        return name.get();
    }

    public void setName(String value) {
        name.set(value);
    }

    public StringProperty nameProperty() {
        return name;
    }

    public double getSize() {
        return size.get();
    }

    public void setSize(double value) {
        size.set(value);
    }

    public DoubleProperty sizeProperty() {
        return size;
    }
}
