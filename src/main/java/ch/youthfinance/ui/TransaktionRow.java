package ch.youthfinance.ui;

import ch.youthfinance.model.Transaktion;
import ch.youthfinance.util.Fmt;
import javafx.geometry.Pos;
import javafx.scene.Node;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.VBox;

/** Baut eine Transaktionszeile. Wird im Dashboard und in «Ausgaben» identisch verwendet (Ähnlichkeit). */
public final class TransaktionRow {

    private TransaktionRow() {
    }

    public static Node create(Transaktion t) {
        Label name = new Label(t.name());
        name.getStyleClass().add("row-title");
        Label datum = new Label(Fmt.datum(t.datum()));
        datum.getStyleClass().add("row-meta");
        VBox links = new VBox(3, name, datum);

        Label betrag = new Label(Fmt.signiert(t.betrag()));
        betrag.getStyleClass().add("row-amount");
        if (!t.istAusgabe()) {
            betrag.getStyleClass().add("amount-in");
        }
        Label kategorie = new Label(t.kategorie());
        kategorie.getStyleClass().add("row-meta");
        VBox rechts = new VBox(3, betrag, kategorie);
        rechts.setAlignment(Pos.TOP_RIGHT);

        Region abstand = new Region();
        HBox.setHgrow(abstand, Priority.ALWAYS);

        HBox zeile = new HBox(links, abstand, rechts);
        zeile.getStyleClass().add("tx-row");
        return zeile;
    }
}
