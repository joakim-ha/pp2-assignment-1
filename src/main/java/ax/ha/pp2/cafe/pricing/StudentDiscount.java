package ax.ha.pp2.cafe.pricing;

import java.util.List;

import ax.ha.pp2.cafe.model.OrderLine;

/** Studentrabatt: 15 procent av beställningens summa, avrundat nedåt till hela cent. */
public class StudentDiscount implements PricingStrategy {
    @Override
    public long discountCents(List<OrderLine> lines) {
        // TODO del A
        throw new UnsupportedOperationException("Inte implementerad än");
    }
}
