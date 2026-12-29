# Inlämning 1: Kafékassan

Startkod för inlämning 1 i Programmeringsparadigmer 2. Hela uppgiftsbeskrivningen finns i Canvas.

Projektet är ett Maven-projekt. Öppna mappen i IntelliJ IDEA, så känns det igen automatiskt.

| Var | Innehåll |
| --- | --- |
| `src/main/java/ax/ha/pp2/cafe/` | Rotpaketet med `Main`. Resten ligger i underpaket. |
| `.model` | Färdigt: `Category`, `Item`, `Product`, `Drink` (dryck med tillägg), `Extra`, `OrderLine`, `Order` och `Money` |
| `.data` | Färdigt: `Menu` med kaféets varor. Du använder den i `Main`, till exempel `menu.get("KAFFE")`. |
| `.pricing` | Del A: `PricingStrategy` (färdigt) och kodskeletten `StudentDiscount`, `Campaigns` och `BestOf`. Del B: kodskeletten `OnlyBetween`, `MaxDiscount` och `DoubleDiscount`. Här skriver du också deras basklass `PricingDecorator`. |
| `.register` | Del A och C: kodskelettet `Register` och gränssnittet `OrderListener` (färdigt) |
| `.listener` | Del C: kodskeletten `ReceiptPrinter` och `StampCard`. Del D: kodskelettet `LedgerAdapter` |
| `src/main/resources/` | `menu.csv`: varorna i menyn med id, namn, kategori och pris i cent |
| `src/test/java/ax/ha/pp2/cafe/` | Färdiga tester för del A–C (`PricingTest`, `PricingDecoratorTest`, `RegisterTest`), `DrinkTest` för den färdiga `Drink`, och `LedgerAdapterTest` med ett exempeltest för del D, där du skriver resten av testerna själv. Testerna ligger i samma underpaket som koden de testar. |
| `docs/ledger-client/` | Del D: Javadoc för bokföringssystemets bibliotek. Öppna `apidocs/index.html` i webbläsaren. |
| `lib/` | Del D: biblioteket som jar-fil i ett lokalt Maven-arkiv. `pom.xml` pekar redan på den. |
| `uml/` | Färdiga klassdiagram som visar vad du ska bygga: `pricing.png` (del A och B) och `listeners.png` (del C och D), med källfiler i Mermaid (`.mmd`) |
| `answers/` | Dina svar på frågorna i del E |

Kommentarer som `// TODO del A` visar vad som ska skrivas i vilken del. `Campaigns`, `Register` och `Main` ändras i flera delar. I IntelliJ ser du alla TODO-kommentarer under **View > Tool Windows > TODO**. Ta bort kommentaren när du är klar med den.

Hittar IntelliJ inte `com.example.ledger`? Öppna Maven-fönstret och välj **Reload All Maven Projects**.

Kör testerna genom att högerklicka på `src/test/java` och välja **Run 'All Tests'**, eller med `mvn test` i en terminal. I början är bara `DrinkTest` grön och resten röda: det är meningen.

Vid varje push kör GitHub `mvn test` automatiskt (`.github/workflows/tests.yml`). Resultatet syns som en grön bock eller ett rött kryss vid commiten, och under fliken **Actions** ser du vilket test som gick fel.
