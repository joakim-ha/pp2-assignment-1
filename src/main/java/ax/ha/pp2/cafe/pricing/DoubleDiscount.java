package ax.ha.pp2.cafe.pricing;

import java.util.List;

import ax.ha.pp2.cafe.model.OrderLine;

/**
 * Dubbelt så stor rabatt som den inre prisregeln ger (del B).
 * Kodskelettet implementerar PricingStrategy direkt. Flytta det som är gemensamt för de tre
 * dekoratörerna till basklassen PricingDecorator, som du skriver enligt klassdiagrammet.
 * Konstruktorns signatur får inte ändras.
 */
public class DoubleDiscount implements PricingStrategy {

    public DoubleDiscount(PricingStrategy inner) {
        // TODO del B
    }

    @Override
    public long discountCents(List<OrderLine> lines) {
        // TODO del B
        throw new UnsupportedOperationException("Inte implementerad än");
    }
}
