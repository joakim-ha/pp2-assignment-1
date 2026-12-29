package ax.ha.pp2.cafe.listener;

import ax.ha.pp2.cafe.model.Order;
import ax.ha.pp2.cafe.register.OrderListener;

/**
 * Stämpelkort: en stämpel per dryck, med eller utan tillägg, för kunder med kund-id.
 * Tio stämplar ger en gratis dryck.
 */
public class StampCard implements OrderListener {

    @Override
    public void orderCompleted(Order order) {
        // TODO del C
        throw new UnsupportedOperationException("Inte implementerad än");
    }

    /** Antal stämplar kunden har samlat. 0 för okända kunder. */
    public int stamps(String customerId) {
        // TODO del C
        throw new UnsupportedOperationException("Inte implementerad än");
    }

    /** Antal gratis drycker kunden har tjänat in: en per tio stämplar. */
    public int freeDrinks(String customerId) {
        // TODO del C
        throw new UnsupportedOperationException("Inte implementerad än");
    }
}
