package ax.ha.pp2.cafe.pricing;

import java.time.Clock;
import java.time.LocalTime;
import java.util.List;

import ax.ha.pp2.cafe.model.OrderLine;

/**
 * Den inre prisregeln gäller bara från start till, men inte med, end (del B). Annars är rabatten 0.
 * Tiden läses från klockan som skickas in, aldrig direkt från datorn.
 * Kodskelettet implementerar PricingStrategy direkt. Flytta det som är gemensamt för de tre
 * dekoratörerna till basklassen PricingDecorator, som du skriver enligt klassdiagrammet.
 * Konstruktorns signatur får inte ändras.
 */
public class OnlyBetween implements PricingStrategy {

    public OnlyBetween(PricingStrategy inner, LocalTime start, LocalTime end, Clock clock) {
        // TODO del B
    }

    @Override
    public long discountCents(List<OrderLine> lines) {
        // TODO del B
        throw new UnsupportedOperationException("Inte implementerad än");
    }
}
