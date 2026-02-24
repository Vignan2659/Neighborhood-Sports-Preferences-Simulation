package edu.iastate.cs2280.hw1;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;

/**
 * JUnit 5 test for Basketball household.
 * @author Vignan Karthikeya
 */
public class BasketballTest {
    @Test
    public void testToString() {
        NeighborhoodGrid grid = new NeighborhoodGrid(1);
        Basketball b = new Basketball(grid, 0, 0, 2);
        assertEquals("B2 ", b.toString());
    }

    @Test
    public void testGetPreference() {
        NeighborhoodGrid grid = new NeighborhoodGrid(1);
        Basketball b = new Basketball(grid, 0, 0, 1);
        assertEquals(Sports.BASKETBALL, b.getPreference());
    }

    @Test
    public void testGetInterest() {
        NeighborhoodGrid grid = new NeighborhoodGrid(1);
        Basketball b = new Basketball(grid, 0, 0, 3);
        assertEquals(3, b.getInterest());
    }
}
