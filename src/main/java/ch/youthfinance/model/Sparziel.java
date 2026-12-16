package ch.youthfinance.model;

import java.time.LocalDate;

/** Ein Sparziel mit bisher gespartem Betrag und monatlichem Sparbetrag. */
public record Sparziel(String name, double zielbetrag, double gespart,
                       LocalDate zieldatum, String kategorie, double sparrate) {
    /** Fortschritt zwischen 0.0 und 1.0 (für die ProgressBar). */
    public double fortschritt() {
        return zielbetrag <= 0 ? 0 : Math.min(1.0, gespart / zielbetrag);
    }
}
