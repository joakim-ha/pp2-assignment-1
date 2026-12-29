package ax.ha.pp2.cafe.listener;

import com.example.ledger.LedgerClient;

import ax.ha.pp2.cafe.model.Order;
import ax.ha.pp2.cafe.register.OrderListener;

/**
 * Adapter mellan kassan och bokföringssystemet: kassan ser en OrderListener, och varje köp
 * översätts till ett anrop till LedgerClient (del D). Konstruktorns signatur får inte ändras.
 */
public class LedgerAdapter implements OrderListener {

    public LedgerAdapter(LedgerClient ledger) {
        // TODO del D
    }

    @Override
    public void orderCompleted(Order order) {
        // TODO del D
        throw new UnsupportedOperationException("Inte implementerad än");
    }
}
