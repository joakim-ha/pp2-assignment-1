package ax.ha.pp2.cafe.pricing;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.time.Clock;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.ZoneId;
import java.util.List;

import org.junit.jupiter.api.Test;

import ax.ha.pp2.cafe.model.Category;
import ax.ha.pp2.cafe.model.OrderLine;
import ax.ha.pp2.cafe.model.Product;

/** Färdiga tester för del B. Ändra dem inte. Du får lägga till egna. */
class PricingDecoratorTest {
    private static final ZoneId ZONE = ZoneId.of("Europe/Mariehamn");
    private static final Product COFFEE = new Product("KAFFE", "Kaffe", Category.COFFEE, 300);
    private static final List<OrderLine> THREE_COFFEES = List.of(new OrderLine(COFFEE, 3));

    // En enkel prisregel att slå in: alltid 3 euro i rabatt.
    private static final PricingStrategy THREE_EUROS = lines -> 300;

    // En klocka som alltid visar samma tid gör testerna oberoende av när de körs.
    private static Clock at(int hour, int minute) {
        return Clock.fixed(LocalDateTime.of(2027, 1, 20, hour, minute).atZone(ZONE).toInstant(), ZONE);
    }

    private static PricingStrategy morningOnly(Clock clock) {
        return new OnlyBetween(THREE_EUROS, LocalTime.of(8, 0), LocalTime.of(10, 30), clock);
    }

    @Test
    void onlyBetweenIncludesTheStartButNotTheEnd() {
        assertEquals(0, morningOnly(at(7, 59)).discountCents(THREE_COFFEES));
        assertEquals(300, morningOnly(at(8, 0)).discountCents(THREE_COFFEES));
        assertEquals(300, morningOnly(at(10, 29)).discountCents(THREE_COFFEES));
        assertEquals(0, morningOnly(at(10, 30)).discountCents(THREE_COFFEES));
    }

    @Test
    void maxDiscountLimitsOnlyLargeDiscounts() {
        assertEquals(200, new MaxDiscount(THREE_EUROS, 200).discountCents(THREE_COFFEES));
        assertEquals(300, new MaxDiscount(THREE_EUROS, 500).discountCents(THREE_COFFEES));
    }

    @Test
    void doubleDiscountDoubles() {
        assertEquals(600, new DoubleDiscount(THREE_EUROS).discountCents(THREE_COFFEES));
    }

    @Test
    void theOrderOfTheLayersMatters() {
        assertEquals(500, new MaxDiscount(new DoubleDiscount(THREE_EUROS), 500).discountCents(THREE_COFFEES));
        assertEquals(600, new DoubleDiscount(new MaxDiscount(THREE_EUROS, 500)).discountCents(THREE_COFFEES));
    }

    @Test
    void aMissingInnerRuleIsRejected() {
        assertThrows(IllegalArgumentException.class, () -> new DoubleDiscount(null));
    }

    @Test
    void happyHourIsOneEuroPerCoffeeBetweenTwoAndFour() {
        assertEquals(0, Campaigns.happyHour(at(13, 59)).discountCents(THREE_COFFEES));
        assertEquals(300, Campaigns.happyHour(at(14, 0)).discountCents(THREE_COFFEES));
        assertEquals(0, Campaigns.happyHour(at(16, 0)).discountCents(THREE_COFFEES));
    }
}
