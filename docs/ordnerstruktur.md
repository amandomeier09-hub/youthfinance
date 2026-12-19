# Ordnerstruktur YouthFinance

Stand: 19.12.2026. Dokumentiert die Bereinigung des Projektordners und die Regeln für neue Dateien.

## A. Ausgangssituation

Der Ordner enthält ein einzelnes Projekt: eine JavaFX-App mit Maven. Der Quellcode folgte bereits dem Maven-Standard (`src/main/java`, `src/main/resources`) und war nach Aufgaben in Pakete getrennt.

Festgestellte Probleme:

- Die sechs Bilder in `docs/soll-ist/` waren irreführend benannt. `-v2` klang nach der neueren Fassung, zeigte aber die **ursprüngliche** Skizze. Die Dateien ohne Zusatz zeigten die **überarbeitete** Skizze.
- Dieselben Bilder begannen gross (`Vergleich-…`), alle FXML- und CSS-Dateien sind klein geschrieben.
- `docs/` war nicht in Git gesichert und im README nicht erwähnt.

Es gibt keine doppelten Dateien (die Bilder wurden per Prüfsumme verglichen) und keine losen temporären Dateien.

## B. Neue Ordnerstruktur

```text
youthfinance/
├── .gitignore
├── README.md
├── pom.xml
├── docs/
│   ├── ordnerstruktur.md
│   └── soll-ist/
│       ├── ausgaben-skizze-original.png
│       ├── ausgaben-skizze-ueberarbeitet.png
│       ├── dashboard-skizze-original.png
│       ├── dashboard-skizze-ueberarbeitet.png
│       ├── sparziele-skizze-original.png
│       └── sparziele-skizze-ueberarbeitet.png
└── src/main/
    ├── java/ch/youthfinance/
    │   ├── Launcher.java
    │   ├── Navigator.java
    │   ├── YouthFinanceApplication.java
    │   ├── controller/
    │   │   ├── AusgabenController.java
    │   │   ├── DashboardController.java
    │   │   ├── MainController.java
    │   │   └── SparzieleController.java
    │   ├── data/
    │   │   └── DemoData.java
    │   ├── model/
    │   │   ├── Sparziel.java
    │   │   └── Transaktion.java
    │   ├── ui/
    │   │   ├── Icon.java
    │   │   └── TransaktionRow.java
    │   └── util/
    │       └── Fmt.java
    └── resources/ch/youthfinance/
        ├── ausgaben-view.fxml
        ├── dashboard-view.fxml
        ├── main-view.fxml
        ├── sparziele-view.fxml
        └── style.css
```

Nur lokal und von Git ignoriert: `.idea/` (IntelliJ-Einstellungen) und `target/` (Build-Ausgabe).

## C. Durchgeführte Änderungen

Umbenannt in `docs/soll-ist/`, Bildinhalt unverändert:

| Vorher | Nachher |
| --- | --- |
| `Vergleich-dashboard-v2.png` | `dashboard-skizze-original.png` |
| `Vergleich-dashboard.png` | `dashboard-skizze-ueberarbeitet.png` |
| `Vergleich-ausgaben-v2.png` | `ausgaben-skizze-original.png` |
| `Vergleich-ausgaben.png` | `ausgaben-skizze-ueberarbeitet.png` |
| `Vergleich-sparziele-v2.png` | `sparziele-skizze-original.png` |
| `Vergleich-sparziele.png` | `sparziele-skizze-ueberarbeitet.png` |

- Neu: diese Datei. Ordner wurden keine erstellt, verschoben oder umbenannt.
- Angepasst: `README.md` beschreibt jetzt auch `docs/`. Innerhalb des Projekts verwies keine Datei auf die alten Bildnamen.
- Gelöscht: nichts.

Bewusst nicht verändert:

- **Java-Code, FXML und CSS.** `Navigator` und `YouthFinanceApplication` laden die FXML-Dateien relativ zum Paket `ch.youthfinance`, `main-view.fxml` bindet `style.css` relativ ein. Bei vier Ansichten brächte ein zusätzlicher Unterordner nur Risiko.
- **`pom.xml` und `.gitignore`.** Beide passen zum Projekt.
- **`.idea/` und `target/`.** Werden von IntelliJ und Maven verwaltet.

## D. Technische Überprüfung

Geprüft in einer Kopie des Projekts mit JDK 25 und dem Maven aus IntelliJ 2025.2.4:

| Prüfung | Ergebnis |
| --- | --- |
| `mvn clean verify` vor und nach der Änderung | erfolgreich |
| Klassen und Ressourcen vorher/nachher verglichen | identisch |
| Start mit `mvn javafx:run` (Ausgangsstand, gleicher Code) | Fenster «YouthFinance» geöffnet |
| Dashboard, Ausgaben und Sparziele laden, aktive Seite markiert | erfolgreich |
| Sparbetrag berechnen, Sparziel speichern, Ausgaben suchen | erfolgreich |

Das Projekt enthält keine eigenen automatischen Tests. Die Ansichten wurden mit einem temporären Prüfprogramm getestet, das nicht zum Projekt gehört. Der Start über IntelliJ wurde nicht getestet.

Offene Punkte:

1. In `.idea/misc.xml` ist JDK 21 eingestellt, das Projekt verlangt JDK 23 oder neuer. In IntelliJ unter *File > Project Structure > Project > SDK* das installierte JDK 25 wählen.
2. `mvn` war in der Git-Bash-Umgebung nicht als Befehl verfügbar. In IntelliJ geht der Start über das Maven-Fenster (*Plugins > javafx > javafx:run*).
3. Auf beiden Dashboard-Bildern ist der Navigationsknopf «Dashboard» nicht als aktiv markiert. In der App ist er markiert, die Screenshots sind also in diesem Punkt nicht aktuell.
4. Dokumente ausserhalb dieses Ordners, die auf die alten Bildnamen verweisen, wurden nicht geprüft.
5. Der alte Remote-Branch `claude/project-thread-4kp3kw` enthält Build- und IDE-Dateien, aber keine `.gitignore`. Nicht in `main` übernehmen.

## E. Empfehlungen

Wohin mit neuen Dateien:

| Datei | Ort | Namensregel |
| --- | --- | --- |
| Java-Klasse | passendes Paket unter `src/main/java/ch/youthfinance/` | `PascalCase.java` |
| Controller | `controller/` | `<Name>Controller.java` |
| Ansicht | `src/main/resources/ch/youthfinance/` | `<name>-view.fxml` |
| Test | `src/test/java/ch/youthfinance/` | `<Klasse>Test.java` |
| Dokumentation und Bilder | `docs/` | `kebab-case`, ohne Umlaute und Leerzeichen |

So bleibt die Struktur sauber:

- Den Inhalt im Namen beschreiben, statt `-v2`, `-neu` oder `-final` anzuhängen. Ältere Fassungen hebt Git auf.
- Nach jeder abgeschlossenen Änderung committen und vorher `git status` prüfen.
- `target/` und `.idea/` nie einchecken.
- FXML-Dateien nur zusammen mit den Pfaden in `Navigator` und `YouthFinanceApplication` verschieben.
- Erst ab etwa zehn Ansichten einen Unterordner `view/` einführen.
