package ax.ha.pp2.cafe.model;

import java.time.LocalDateTime;
import java.util.List;

/**
 * En genomförd beställning. Oföränderlig: raderna kopieras i konstruktorn.
 * {@code customerId} är tom för kunder utan stämpelkort.
 */
public record Order(String id, LocalDateTime time, String customerId, List<OrderLine> lines, long discountCents) {
    public Order {
        lines = List.copyOf(lines);
        if (customerId == null) {
            customerId = "";
        }
        if (discountCents < 0) {
            throw new IllegalArgumentException("negativ rabatt: " + discountCents);
        }
    }

    public long subtotalCents() {
        long sum = 0;
        for (OrderLine line : lines) {
            sum += line.lineTotalCents();
        }
        return sum;
    }

    public long totalCents() {
        return subtotalCents() - discountCents;
    }
}
