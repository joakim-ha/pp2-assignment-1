package ax.ha.pp2.cafe.pricing;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.List;

import org.junit.jupiter.api.Test;

import ax.ha.pp2.cafe.model.Category;
import ax.ha.pp2.cafe.model.OrderLine;
import ax.ha.pp2.cafe.model.Product;

/** Färdiga tester för del A1. Ändra dem inte. Du får lägga till egna. */
class PricingTest {
    private static final Product COFFEE = new Product("KAFFE", "Kaffe", Category.COFFEE, 300);
    private static final Product LATTE = new Product("LATTE", "Caffe latte", Category.COFFEE, 420);
    private static final Product TEA = new Product("TE", "Te", Category.TEA, 280);
    private static final Product BUN = new Product("BULLE", "Kanelbulle", Category.PASTRY, 320);
    private static final Product MUFFIN = new Product("MUFFIN", "Muffin", Category.PASTRY, 350);
    private static final Product CAKE = new Product("KAKA", "Kaka", Category.PASTRY, 380);

    @Test
    void studentDiscountIsFifteenPercent() {
        assertEquals(90, new StudentDiscount().discountCents(List.of(new OrderLine(COFFEE, 2))));
    }

    @Test
    void studentDiscountIsRoundedDown() {
        // 15 procent av 3,50 är 52,5 cent.
        assertEquals(52, new StudentDiscount().discountCents(List.of(new OrderLine(MUFFIN, 1))));
    }

    @Test
    void perItemCountsEverySingleItemInTheCategory() {
        List<OrderLine> order = List.of(new OrderLine(COFFEE, 2), new OrderLine(LATTE, 1), new OrderLine(TEA, 1));
        assertEquals(300, Campaigns.perItem(Category.COFFEE, 100).discountCents(order));
        assertEquals(50, Campaigns.perItem(Category.TEA, 50).discountCents(order));
        assertEquals(0, Campaigns.perItem(Category.SANDWICH, 100).discountCents(order));
    }

    @Test
    void threeForTwoGivesTheCheapestForFree() {
        List<OrderLine> order = List.of(new OrderLine(CAKE, 1), new OrderLine(BUN, 1), new OrderLine(MUFFIN, 1));
        assertEquals(320, Campaigns.threeForTwo(Category.PASTRY).discountCents(order));
    }

    @Test
    void threeForTwoCountsOnlyItemsInTheCategory() {
        List<OrderLine> order = List.of(new OrderLine(BUN, 2), new OrderLine(COFFEE, 3));
        assertEquals(0, Campaigns.threeForTwo(Category.PASTRY).discountCents(order));
    }

    @Test
    void threeForTwoCountsEverySingleItem() {
        PricingStrategy campaign = Campaigns.threeForTwo(Category.PASTRY);
        // Sex bakverk: de två billigaste är gratis.
        assertEquals(640, campaign.discountCents(List.of(new OrderLine(CAKE, 4), new OrderLine(BUN, 2))));
        // Fem bakverk: bara ett är gratis.
        assertEquals(320, campaign.discountCents(List.of(new OrderLine(BUN, 1), new OrderLine(CAKE, 4))));
    }

    @Test
    void bestOfChoosesTheLargestDiscount() {
        PricingStrategy best = new BestOf(new StudentDiscount(), Campaigns.threeForTwo(Category.PASTRY));
        assertEquals(320, best.discountCents(List.of(new OrderLine(BUN, 3))));
        assertEquals(45, best.discountCents(List.of(new OrderLine(COFFEE, 1))));
    }

    @Test
    void bestOfWithoutStrategiesGivesNoDiscount() {
        assertEquals(0, new BestOf().discountCents(List.of(new OrderLine(COFFEE, 1))));
    }
}
