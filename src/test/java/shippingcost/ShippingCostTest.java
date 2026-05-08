package shippingcost;

import static org.junit.Assert.assertEquals;

import org.junit.Test;

public class ShippingCostTest {

    @Test
    public void testBelow100Km() {

        int userkm = 50;

        int expectedCost = 250;

        int actualCost;

        if (userkm <= 100) {

            actualCost = userkm * 5;

        } else if (userkm <= 300) {

            actualCost = (100 * 5) + ((userkm - 100) * 4);

        } else {

            actualCost = (100 * 5)
                    + (200 * 4)
                    + ((userkm - 300) * 3);
        }

        assertEquals(expectedCost, actualCost);
    }

    @Test
    public void testExactly100Km() {

        int userkm = 100;

        int expectedCost = 500;

        int actualCost = userkm * 5;

        assertEquals(expectedCost, actualCost);
    }

    @Test
    public void testBetween100And300Km() {

        int userkm = 150;

        int expectedCost = 700;

        int actualCost = (100 * 5)
                + ((userkm - 100) * 4);

        assertEquals(expectedCost, actualCost);
    }

    @Test
    public void testAbove300Km() {

        int userkm = 400;

        int expectedCost = 1600;

        int actualCost = (100 * 5)
                + (200 * 4)
                + ((userkm - 300) * 3);

        assertEquals(expectedCost, actualCost);
    }
}