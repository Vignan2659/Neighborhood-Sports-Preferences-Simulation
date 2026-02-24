package edu.iastate.cs2280.hw1;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;

/**
 * JUnit 5 test for Baseball household.
 * @author Vignan Karthikeya
 */
public class BaseballTest {
    @Test
    public void testToString() {
        NeighborhoodGrid grid = new NeighborhoodGrid(1);
        Baseball b = new Baseball(grid, 0, 0, 3);
        assertEquals("A3 ", b.toString());
    }

    @Test
    public void testGetPreference() {
        NeighborhoodGrid grid = new NeighborhoodGrid(1);
        Baseball b = new Baseball(grid, 0, 0, 2);
        assertEquals(Sports.BASEBALL, b.getPreference());
    }

    @Test
    public void testGetInterest() {
        NeighborhoodGrid grid = new NeighborhoodGrid(1);
        Baseball b = new Baseball(grid, 0, 0, 1);
        assertEquals(1, b.getInterest());
    }
}
