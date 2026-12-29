package ax.ha.pp2.cafe.register;

import ax.ha.pp2.cafe.model.Order;

/** Anropas av kassan efter varje genomfört köp. */
@FunctionalInterface
public interface OrderListener {
    void orderCompleted(Order order);
}
