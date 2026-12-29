package ax.ha.pp2.cafe.model;

/** En rad i en beställning: en vara och hur många. */
public record OrderLine(Item item, int quantity) {
    public OrderLine {
        if (item == null) {
            throw new IllegalArgumentException("vara saknas");
        }
        if (quantity < 1) {
            throw new IllegalArgumentException("antal måste vara minst 1: " + quantity);
        }
    }

    public long lineTotalCents() {
        return item.priceCents() * quantity;
    }
}
