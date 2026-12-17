# Basketball England – Registration tests (G + VG)

Projektet testar registreringsformuläret för Basketball England med Java (17 eller senare), Maven, Selenium WebDriver,
Cucumber och JUnit 4. Testerna består av ett positivt scenario och tre negativa exempel i ett Scenario Outline. Samma
fyra testfall körs i Chrome och Firefox.

## Kör lokalt

Öppna projektmappen som innehåller `pom.xml` i IntelliJ IDEA. Java, Maven, Chrome och Firefox behöver vara installerade.
Selenium Manager hämtar normalt rätt drivrutiner automatiskt.

Kör följande kommandon i terminalen (PowerShell):

```powershell
mvn test "-Dbrowser=chrome"
mvn test "-Dbrowser=firefox"
```

Selenium öppnar `site/Register.html` direkt via en lokal `file:`-adress. Ingen webbserver behövs. Lägg till
`"-Dheadless=true"` för att köra webbläsaren utan fönster.

## Testfall och resultat

Testerna kördes lokalt i Windows 11 den 16 december 2026 med Java 25 och Maven 3.9.14. Projektet kompileras för Java 17.

| Testfall                           | Chrome  | Firefox |
|------------------------------------|---------|---------|
| Lyckad registrering                | Godkänt | Godkänt |
| Efternamn saknas                   | Godkänt | Godkänt |
| Lösenorden matchar inte            | Godkänt | Godkänt |
| Användarvillkoren är inte godkända | Godkänt | Godkänt |

Båda webbläsarna gav `BUILD SUCCESS` med 4 godkända testfall, 0 failures, 0 errors och 0 skipped. Chrome kördes två
gånger med samma resultat. Selenium visade en CDP-varning i Chrome, men alla tester gick igenom.

Cucumber-rapporten finns i `target/cucumber-report.html` och skrivs över vid nästa lokala körning.

## Projektets filer

- `pom.xml` – projektets beroenden och Maven-konfiguration.
- `src/test/resources/features/registration.feature` – testfall enligt BDD med Given, When och Then samt Scenario
  Outline.
- `src/test/java/tests/RegistrationSteps.java` – Selenium-kod, JUnit-verifieringar och en privat metod med explicit
  wait.
- `src/test/java/tests/RunCucumberTest.java` – startar Cucumber via JUnit.
- `.github/workflows/tests.yml` – automatiska tester i Chrome och Firefox.
- `site/` – originalfilerna från Register.zip, utan ändringar i HTML, JavaScript eller CSS.

## GitHub Actions

Arbetsflödet är konfigurerat för att köra testerna automatiskt i Chrome och Firefox vid push och pull request. Det kan
även startas manuellt. Testerna körs utan webbläsarfönster (headless). Resultat och testrapporter finns under Actions
efter en körning. Testerna har även körts automatiskt via GitHub Actions i både Chrome och Firefox. Båda körningarna
slutfördes med status Success.

## Begränsningar

Registreringssidan är en lokal, statisk kopia av webbplatsen. Det positiva testet kontrollerar att bekräftelsesidan
visas, inte att ett verkligt konto sparas i en databas. Resultatet kan påverkas av webbläsarens hantering av lokala
POST-formulär och externa resurser i originalfilerna.
