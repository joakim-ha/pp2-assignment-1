package ax.ha.pp2.cafe.model;

import java.util.List;

/**
 * En dryck med tillägg: en basprodukt och en lista med tillägg. Samma tillägg får finnas flera gånger.
 * Oföränderlig: listan kopieras i konstruktorn.
 */
public record Drink(Product base, List<Extra> extras) implements Item {
    public Drink {
        if (base == null || !base.category().isDrink()) {
            throw new IllegalArgumentException("Tillägg kan bara läggas på drycker");
        }
        extras = List.copyOf(extras);
    }

    @Override
    public long priceCents() {
        long sum = base.priceCents();
        for (Extra extra : extras) {
            sum += extra.priceCents();
        }
        return sum;
    }

    @Override
    public String description() {
        StringBuilder text = new StringBuilder(base.description());
        for (Extra extra : extras) {
            text.append(", ").append(extra.label());
        }
        return text.toString();
    }

    @Override
    public Category category() {
        return base.category();
    }
}
