package ch.youthfinance;

import javafx.application.Application;

/** Einstiegspunkt (separate Klasse, damit die App auch ohne Modulsystem startet). */
public class Launcher {
    public static void main(String[] args) {
        Application.launch(YouthFinanceApplication.class, args);
    }
}
