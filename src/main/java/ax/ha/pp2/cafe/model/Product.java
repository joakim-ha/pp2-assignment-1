package ax.ha.pp2.cafe.model;

/** En produkt på menyn. Priset är i cent. */
public record Product(String id, String name, Category category, long priceCents) implements Item {
    public Product {
        if (id == null || id.isBlank()) {
            throw new IllegalArgumentException("id saknas");
        }
        if (priceCents < 0) {
            throw new IllegalArgumentException("negativt pris: " + priceCents);
        }
    }

    @Override
    public String description() {
        return name;
    }
}
