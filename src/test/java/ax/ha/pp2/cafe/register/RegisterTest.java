package ax.ha.pp2.cafe.register;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.time.Clock;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.Test;

import ax.ha.pp2.cafe.listener.ReceiptPrinter;
import ax.ha.pp2.cafe.listener.StampCard;
import ax.ha.pp2.cafe.model.Category;
import ax.ha.pp2.cafe.model.Drink;
import ax.ha.pp2.cafe.model.Extra;
import ax.ha.pp2.cafe.model.Order;
import ax.ha.pp2.cafe.model.OrderLine;
import ax.ha.pp2.cafe.model.Product;
import ax.ha.pp2.cafe.pricing.Campaigns;
import ax.ha.pp2.cafe.pricing.StudentDiscount;

/** Färdiga tester för del A2 och C. Ändra dem inte. Du får lägga till egna. */
class RegisterTest {
    private static final ZoneId ZONE = ZoneId.of("Europe/Mariehamn");
    private static final Product COFFEE = new Product("KAFFE", "Kaffe", Category.COFFEE, 300);
    private static final Product LATTE = new Product("LATTE", "Caffe latte", Category.COFFEE, 420);
    private static final Product TEA = new Product("TE", "Te", Category.TEA, 280);
    private static final Product BUN = new Product("BULLE", "Kanelbulle", Category.PASTRY, 320);

    private static Clock at(int hour, int minute) {
        return Clock.fixed(LocalDateTime.of(2027, 1, 20, hour, minute).atZone(ZONE).toInstant(), ZONE);
    }

    // ---------- Del A2: kassan ----------

    @Test
    void checkoutCreatesNumberedOrdersAndStartsANewPurchase() {
        Register register = new Register(Campaigns.none(), at(9, 15));
        register.addItem(COFFEE, 2);
        Order first = register.checkout("C001");
        assertEquals("K0001", first.id());
        assertEquals(LocalDateTime.of(2027, 1, 20, 9, 15), first.time());
        assertEquals("C001", first.customerId());
        assertTrue(register.currentLines().isEmpty());
        register.addItem(TEA, 1);
        assertEquals("K0002", register.checkout("").id());
    }

    @Test
    void currentLinesCannotBeChanged() {
        Register register = new Register(Campaigns.none(), at(9, 0));
        register.addItem(COFFEE, 1);
        assertThrows(UnsupportedOperationException.class,
                () -> register.currentLines().add(new OrderLine(TEA, 1)));
    }

    @Test
    void emptyCheckoutThrows() {
        Register register = new Register(Campaigns.none(), at(9, 0));
        assertThrows(IllegalStateException.class, () -> register.checkout(""));
    }

    @Test
    void discountNeverExceedsTheSubtotal() {
        // En prisregel som lambda: 100 euro i rabatt, oavsett vad som köps.
        Register register = new Register(lines -> 10_000, at(10, 0));
        register.addItem(TEA, 1);
        Order order = register.checkout("");
        assertEquals(280, order.discountCents());
        assertEquals(0, order.totalCents());
    }

    // ---------- Del C: lyssnare ----------

    @Test
    void listenersAreNotifiedAndCanBeRemoved() {
        Register register = new Register(Campaigns.none(), at(9, 0));
        List<String> seen = new ArrayList<>();
        OrderListener listener = order -> seen.add(order.id());
        register.addListener(listener);
        register.addItem(COFFEE, 1);
        register.checkout("");
        register.removeListener(listener);
        register.addItem(COFFEE, 1);
        register.checkout("");
        assertEquals(List.of("K0001"), seen);
    }

    @Test
    void failingListenerDoesNotStopTheOthers() {
        Register register = new Register(Campaigns.none(), at(9, 0));
        List<String> seen = new ArrayList<>();
        register.addListener(order -> {
            throw new IllegalStateException("skrivaren är slut på papper");
        });
        register.addListener(order -> seen.add(order.id()));
        register.addItem(COFFEE, 1);
        Order order = assertDoesNotThrow(() -> register.checkout(""));
        assertEquals("K0001", order.id());
        assertEquals(List.of("K0001"), seen);
    }

    @Test
    void receiptFormat() {
        // Kvittot skrivs till en ByteArrayOutputStream i stället för till skärmen.
        ByteArrayOutputStream bytes = new ByteArrayOutputStream();
        Register register = new Register(new StudentDiscount(), at(9, 0));
        register.addListener(new ReceiptPrinter(new PrintStream(bytes, true, StandardCharsets.UTF_8)));
        register.addItem(COFFEE, 2);
        register.addItem(new Drink(TEA, List.of(Extra.OAT_MILK)), 1);
        register.checkout("");
        String expected = """
                Kvitto K0001
                2 x Kaffe: 6,00
                1 x Te, havremjölk: 3,20
                Rabatt: -1,38
                Totalt: 7,82 euro
                """;
        assertEquals(expected, bytes.toString(StandardCharsets.UTF_8).replace("\r\n", "\n"));
    }

    @Test
    void stampCardCountsDrinksForKnownCustomers() {
        StampCard card = new StampCard();
        Register register = new Register(Campaigns.none(), at(9, 0));
        register.addListener(card);
        register.addItem(COFFEE, 4);
        register.addItem(new Drink(LATTE, List.of(Extra.EXTRA_SHOT)), 3);
        register.addItem(BUN, 5);
        register.checkout("C001");
        register.addItem(TEA, 3);
        register.checkout("C001");
        register.addItem(COFFEE, 3);
        register.checkout("");
        assertEquals(10, card.stamps("C001"));
        assertEquals(1, card.freeDrinks("C001"));
        assertEquals(0, card.stamps("C002"));
        assertEquals(0, card.stamps(""));
    }
}
