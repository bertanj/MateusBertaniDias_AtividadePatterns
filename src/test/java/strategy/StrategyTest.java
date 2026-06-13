package strategy;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class StrategyTest {

    @Test
    void noDiscountKeepsSubtotal() {
        assertEquals(200.0, new NoDiscount().apply(200));
    }

    @Test
    void percentageDiscountAppliesPercent() {
        assertEquals(180.0, new PercentageDiscount(10).apply(200));
    }

    @Test
    void fixedDiscountSubtractsAmount() {
        assertEquals(180.0, new FixedDiscount(20).apply(200));
    }

    @Test
    void fixedDiscountNeverGoesNegative() {
        assertEquals(0.0, new FixedDiscount(500).apply(200));
    }

    @Test
    void percentageDiscountNeverGoesNegative() {
        assertEquals(0.0, new PercentageDiscount(150).apply(200));
    }

    @Test
    void cartSwitchesStrategyAtRuntime() {
        Cart cart = new Cart(200, new NoDiscount());
        assertEquals(200.0, cart.total());

        cart.setDiscountStrategy(new PercentageDiscount(10));
        assertEquals(180.0, cart.total());

        cart.setDiscountStrategy(new FixedDiscount(20));
        assertEquals(180.0, cart.total());
    }
}
