package ax.ha.pp2.cafe.register;

import java.time.Clock;
import java.util.List;

import ax.ha.pp2.cafe.model.Item;
import ax.ha.pp2.cafe.model.Order;
import ax.ha.pp2.cafe.model.OrderLine;
import ax.ha.pp2.cafe.pricing.PricingStrategy;

/**
 * Kassan. Den känner bara till gränssnitten PricingStrategy och OrderListener,
 * aldrig de konkreta prisreglerna eller lyssnarna.
 *
 * Kodskelettet kompilerar men har inga fält: vilka fält klassen behöver bestämmer du själv.
 * Signaturerna får inte ändras.
 */
public class Register {
    // TODO del A: fält för köpet, prisregeln och klockan
    // TODO del C: fält för lyssnarna

    public Register(PricingStrategy pricing, Clock clock) {
        // TODO del A
    }

    /** Byter prisregel. Gäller från nästa köp. */
    public void setPricing(PricingStrategy pricing) {
        // TODO del A
        throw new UnsupportedOperationException("Inte implementerad än");
    }

    /** Lägger till en rad i det pågående köpet. */
    public void addItem(Item item, int quantity) {
        // TODO del A
        throw new UnsupportedOperationException("Inte implementerad än");
    }

    /** Raderna i det pågående köpet, som en lista som inte går att ändra. */
    public List<OrderLine> currentLines() {
        // TODO del A
        throw new UnsupportedOperationException("Inte implementerad än");
    }

    /**
     * Avslutar det pågående köpet och returnerar det som en Order.
     * Rabatten räknas ut med prisregeln, men blir aldrig under 0 och aldrig mer än summan.
     * Beställningen får nästa nummer (K0001, K0002 ...) och tiden från klockan.
     * Därefter börjar ett nytt köp utan rader, och alla lyssnare får veta att beställningen är klar.
     * customerId är "" för okända kunder.
     *
     * @throws IllegalStateException om det pågående köpet inte har några rader
     */
    public Order checkout(String customerId) {
        // TODO del A: räkna ut rabatten, skapa beställningen och börja ett nytt köp utan rader
        // TODO del C: meddela lyssnarna
        throw new UnsupportedOperationException("Inte implementerad än");
    }

    public void addListener(OrderListener listener) {
        // TODO del C
        throw new UnsupportedOperationException("Inte implementerad än");
    }

    public void removeListener(OrderListener listener) {
        // TODO del C
        throw new UnsupportedOperationException("Inte implementerad än");
    }
}
