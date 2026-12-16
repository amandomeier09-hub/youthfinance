package ch.youthfinance.data;

import ch.youthfinance.model.Sparziel;
import ch.youthfinance.model.Transaktion;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

import java.time.LocalDate;
import java.time.format.TextStyle;
import java.util.List;
import java.util.Locale;

/**
 * Beispieldaten (Singleton). Alle Views holen ihre Daten hier ab,
 * die UI-Elemente werden daraus dynamisch erzeugt.
 */
public final class DemoData {

    private static final DemoData INSTANCE = new DemoData();

    public static DemoData get() {
        return INSTANCE;
    }

    private final String benutzer = "Elias Weber";

    private final ObservableList<Transaktion> transaktionen = FXCollections.observableArrayList(
            new Transaktion("DönerStop Muttenz", LocalDate.of(2026, 12, 2), -12.50, "Lebensmittel"),
            new Transaktion("Migrolino", LocalDate.of(2026, 12, 1), -18.85, "Mobilität"),
            new Transaktion("Coop", LocalDate.of(2026, 11, 28), -1.70, "Lebensmittel"),
            new Transaktion("Novartis", LocalDate.of(2026, 11, 25), 1200.00, "Lohn")
    );

    private final ObservableList<Sparziel> sparziele = FXCollections.observableArrayList(
            new Sparziel("Motorrad", 19000.00, 4800.00, LocalDate.of(2029, 7, 1), "Fahrzeug", 180.00),
            new Sparziel("Laptop", 2000.00, 400.00, LocalDate.of(2027, 3, 13), "Technik", 320.00)
    );

    private final List<String> sparzielKategorien =
            List.of("Ferien", "Fahrzeug", "Technik", "Notfall", "Sonstiges");

    private DemoData() {
    }

    public String getBenutzer() {
        return benutzer;
    }

    public ObservableList<Transaktion> getTransaktionen() {
        return transaktionen;
    }

    public ObservableList<Sparziel> getSparziele() {
        return sparziele;
    }

    public List<String> getSparzielKategorien() {
        return sparzielKategorien;
    }

    /** Kategorien, die in den Ausgaben vorkommen (für den Filter). */
    public List<String> getAusgabenKategorien() {
        return transaktionen.stream().map(Transaktion::kategorie).distinct().sorted().toList();
    }

    public double getEinnahmen() {
        return transaktionen.stream().filter(t -> !t.istAusgabe()).mapToDouble(Transaktion::betrag).sum();
    }

    public double getAusgaben() {
        return -transaktionen.stream().filter(Transaktion::istAusgabe).mapToDouble(Transaktion::betrag).sum();
    }

    /** "Noch verfügbar": Einnahmen minus Ausgaben. */
    public double getRestbudget() {
        return getEinnahmen() - getAusgaben();
    }

    /** Monatsname der neusten Buchung, z. B. "Dezember". */
    public String getZeitraum() {
        return transaktionen.stream().map(Transaktion::datum).max(LocalDate::compareTo)
                .map(d -> d.getMonth().getDisplayName(TextStyle.FULL, Locale.GERMAN))
                .orElse("-");
    }
}
