package ax.ha.pp2.cafe.pricing;

import java.util.List;

import ax.ha.pp2.cafe.model.OrderLine;

/** Ger den största rabatten av flera strategier, eller 0 om det inte finns några. */
public class BestOf implements PricingStrategy {

    public BestOf(PricingStrategy... strategies) {
        // TODO del A
    }

    @Override
    public long discountCents(List<OrderLine> lines) {
        // TODO del A
        throw new UnsupportedOperationException("Inte implementerad än");
    }
}
