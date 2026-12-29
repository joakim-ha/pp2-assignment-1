package ax.ha.pp2.cafe.pricing;

import java.time.Clock;

import ax.ha.pp2.cafe.model.Category;

/** Fabriksmetoder som skapar kampanjer, så att den som använder dem slipper veta hur de är uppbyggda. */
public final class Campaigns {
    private Campaigns() {
    }

    /**
     * Ett fast belopp i rabatt för varje enskild vara i en kategori.
     * Returnera en lambda, ingen ny klass.
     */
    public static PricingStrategy perItem(Category category, long centsPerItem) {
        // TODO del A
        throw new UnsupportedOperationException("Inte implementerad än");
    }

    /**
     * Tre för två inom en kategori: var tredje vara i kategorin är gratis, och det är
     * de billigaste som blir gratis. Returnera en lambda, ingen ny klass.
     */
    public static PricingStrategy threeForTwo(Category category) {
        // TODO del A
        throw new UnsupportedOperationException("Inte implementerad än");
    }

    /**
     * Happy hour: 1 euro rabatt för varje kaffe från klockan 14.00 till, men inte med, 16.00.
     * Sätt ihop den av perItem och OnlyBetween, utan någon ny klass.
     */
    public static PricingStrategy happyHour(Clock clock) {
        // TODO del B
        throw new UnsupportedOperationException("Inte implementerad än");
    }

    /** Ingen rabatt. Färdig, och ett exempel på en strategi som lambda. */
    public static PricingStrategy none() {
        return lines -> 0;
    }
}
