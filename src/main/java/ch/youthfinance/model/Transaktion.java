package ch.youthfinance.model;

import java.time.LocalDate;

/** Eine Buchung. Ausgaben haben einen negativen, Einnahmen einen positiven Betrag. */
public record Transaktion(String name, LocalDate datum, double betrag, String kategorie) {
    public boolean istAusgabe() {
        return betrag < 0;
    }
}
