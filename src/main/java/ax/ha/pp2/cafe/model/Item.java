package ax.ha.pp2.cafe.model;

/** Något som kan säljas i kassan: en produkt från menyn eller en dryck med tillägg. */
public interface Item {
    long priceCents();

    String description();

    Category category();
}
