package ax.ha.pp2.cafe;

import ax.ha.pp2.cafe.data.Menu;
import ax.ha.pp2.cafe.model.Money;
import ax.ha.pp2.cafe.model.Product;

/** Ett litet demoprogram som du skriver i del C och D. */
public class Main {
    static void main() {
        // Hämta varorna till köpen från menyn. Alla id finns i menu.csv.
        Menu menu = Menu.load();
        Product coffee = menu.get("KAFFE");
        IO.println(coffee.description() + " kostar " + Money.format(coffee.priceCents()) + " euro.");

        // TODO del C: skapa kassan med lyssnare och gör några köp
        // TODO del D: koppla in LedgerAdapter och skriv ut det som har bokförts
    }
}
