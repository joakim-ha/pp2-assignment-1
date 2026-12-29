package ax.ha.pp2.cafe.listener;

import java.io.PrintStream;

import ax.ha.pp2.cafe.model.Order;
import ax.ha.pp2.cafe.register.OrderListener;

/** Skriver ett kvitto för varje köp, i formatet som beskrivs i del C. */
public class ReceiptPrinter implements OrderListener {

    public ReceiptPrinter(PrintStream out) {
        // TODO del C
    }

    @Override
    public void orderCompleted(Order order) {
        // TODO del C
        throw new UnsupportedOperationException("Inte implementerad än");
    }
}
