# YouthFinance – JavaFX-Implementierung (Modul 322)

Start: `mvn javafx:run` oder in IntelliJ die Klasse `ch.youthfinance.Launcher` ausführen (JDK 23+, JavaFX 25).

## Aufbau
- `Launcher` / `YouthFinanceApplication`: Start, lädt `main-view.fxml`
- `Navigator`: ersetzt den center-Bereich des BorderPane, Navigationsleiste bleibt stehen
- `controller/`: je ein Controller pro View (`@FXML`, `initialize()`)
- `model/`: `Transaktion`, `Sparziel` (Records)
- `data/DemoData`: Beispieldaten (ObservableLists), alle Listen/Kennzahlen werden daraus erzeugt
- `ui/TransaktionRow`: dynamisch erzeugte Zeile (Dashboard und Ausgaben identisch)
- `ui/Icon`: SVG-Icons, in FXML als `<Icon name="home"/>`
- `util/Fmt`: Formatierung/Parsing (1’200.00, TT.MM.JJJJ)
- `resources/ch/youthfinance/*.fxml`, `style.css`
- `docs/soll-ist/`: Vergleich Skizze (Soll) und App (Ist) pro Ansicht, je mit `-skizze-original` und `-skizze-ueberarbeitet`
- `docs/ordnerstruktur.md`: Verzeichnisbaum, Ablage- und Namensregeln

## Umgesetzte Verbesserungen
1. Navigation mit Icon + Text, aktive Seite ausgefüllt
2. Einheitlicher Button-Stil (Blau nur für klickbare Elemente)
3. Restbudget gross oben im Dashboard
4. Sparziele bearbeiten (Bearbeiten-Button pro Karte, «Abbrechen» im Formular)
