package ax.ha.pp2.cafe.model;

/** Kategorierna på menyn. Kaffe och te är drycker. */
public enum Category {
    COFFEE, TEA, PASTRY, SANDWICH;

    public boolean isDrink() {
        return this == COFFEE || this == TEA;
    }
}
