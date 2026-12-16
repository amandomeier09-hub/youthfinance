package ch.youthfinance.util;

import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.time.format.ResolverStyle;
import java.util.Locale;
import java.util.Optional;

/** Formatierung und Parsing im Schweizer Stil (1’200.00). */
public final class Fmt {

    private static final DecimalFormat ZAHL;
    private static final DateTimeFormatter ANZEIGE = DateTimeFormatter.ofPattern("dd.MM.yyyy");
    private static final DateTimeFormatter EINGABE =
            DateTimeFormatter.ofPattern("d.M.uuuu").withResolverStyle(ResolverStyle.STRICT);

    static {
        DecimalFormatSymbols s = new DecimalFormatSymbols(Locale.ROOT);
        s.setGroupingSeparator('\u2019');
        s.setDecimalSeparator('.');
        ZAHL = new DecimalFormat("#,##0.00", s);
    }

    private Fmt() {
    }

    public static String zahl(double d) {
        return ZAHL.format(d);
    }

    /** CHF 1’267.30 */
    public static String chf(double d) {
        return "CHF " + zahl(d);
    }

    /** 33.05.- */
    public static String rappen(double d) {
        return zahl(d) + ".-";
    }

    /** "- 12.50.-" bzw. "+ 1’200.00.-" */
    public static String signiert(double d) {
        return (d < 0 ? "- " : "+ ") + zahl(Math.abs(d)) + ".-";
    }

    public static String datum(LocalDate d) {
        return ANZEIGE.format(d);
    }

    public static Optional<Double> parseBetrag(String text) {
        if (text == null) {
            return Optional.empty();
        }
        String s = text.replace("CHF", "").replace("\u2019", "").replace("'", "").replace(" ", "").trim();
        try {
            return Optional.of(Double.parseDouble(s));
        } catch (NumberFormatException e) {
            return Optional.empty();
        }
    }

    public static Optional<LocalDate> parseDatum(String text) {
        if (text == null) {
            return Optional.empty();
        }
        try {
            return Optional.of(LocalDate.parse(text.trim(), EINGABE));
        } catch (DateTimeParseException e) {
            return Optional.empty();
        }
    }
}
