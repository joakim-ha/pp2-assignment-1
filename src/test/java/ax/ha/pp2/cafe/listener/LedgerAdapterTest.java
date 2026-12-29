package ax.ha.pp2.cafe.listener;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

import org.junit.jupiter.api.Test;

import com.example.ledger.LedgerClient;
import com.example.ledger.LedgerEntry;

import ax.ha.pp2.cafe.model.Category;
import ax.ha.pp2.cafe.model.Order;
import ax.ha.pp2.cafe.model.OrderLine;
import ax.ha.pp2.cafe.model.Product;

class LedgerAdapterTest {
    private static final Product COFFEE = new Product("KAFFE", "Kaffe", Category.COFFEE, 300);
    private static final LocalDateTime TIME = LocalDateTime.of(2027, 1, 18, 14, 5);

    // Ett exempel att utgå från: skapa en beställning, skicka den till adaptern
    // och kontrollera vad som har bokförts.
    @Test
    void anOrderIsPostedToTheLedger() {
        LedgerClient ledger = new LedgerClient();
        LedgerAdapter adapter = new LedgerAdapter(ledger);
        adapter.orderCompleted(new Order("K0001", TIME, "C001", List.of(new OrderLine(COFFEE, 2)), 0));

        LedgerEntry expected = new LedgerEntry("18.01.2027", "K0001", new BigDecimal("6.00"), new BigDecimal("0.00"));
        assertEquals(List.of(expected), ledger.entries());
    }

    // TODO del D: skriv resten av testerna här
}
