package ax.ha.pp2.cafe.model;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.List;

import org.junit.jupiter.api.Test;

/** Tester för den färdiga recorden Drink. De är gröna från början och visar hur den används. */
class DrinkTest {
    private static final Product LATTE = new Product("LATTE", "Caffe latte", Category.COFFEE, 420);
    private static final Product BUN = new Product("BULLE", "Kanelbulle", Category.PASTRY, 320);

    @Test
    void extrasAddPriceAndDescription() {
        Drink drink = new Drink(LATTE, List.of(Extra.OAT_MILK, Extra.SYRUP));
        assertEquals(510, drink.priceCents());
        assertEquals("Caffe latte, havremjölk, sirap", drink.description());
        assertEquals(Category.COFFEE, drink.category());
    }

    @Test
    void sameExtraTwiceCountsTwice() {
        Drink drink = new Drink(LATTE, List.of(Extra.EXTRA_SHOT, Extra.EXTRA_SHOT));
        assertEquals(540, drink.priceCents());
    }

    @Test
    void extrasOnFoodAreRejected() {
        assertThrows(IllegalArgumentException.class, () -> new Drink(BUN, List.of(Extra.SYRUP)));
    }
}
