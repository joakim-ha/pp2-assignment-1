package ax.ha.pp2.cafe.pricing;

import java.util.List;

import ax.ha.pp2.cafe.model.OrderLine;

/** En prisregel: hur stor rabatt, i cent, raderna i en beställning ska få. */
@FunctionalInterface
public interface PricingStrategy {
    long discountCents(List<OrderLine> lines);
}
