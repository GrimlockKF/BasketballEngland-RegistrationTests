# Basketball England – Registration tests 

Projektet testar registreringsformuläret för Basketball England med Java (17 eller senare), Maven, Selenium WebDriver,
Cucumber 8 och JUnit 6. Testerna består av ett positivt scenario och tre negativa exempel i ett Scenario Outline. Samma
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

## GitHub Actions

Arbetsflödet är konfigurerat för att köra testerna automatiskt i Chrome och Firefox vid push och pull request. Det kan
även startas manuellt. Testerna körs utan webbläsarfönster (headless). Resultat och testrapporter finns under Actions
efter en körning. För version `a207462` slutfördes båda körningarna med status Success.