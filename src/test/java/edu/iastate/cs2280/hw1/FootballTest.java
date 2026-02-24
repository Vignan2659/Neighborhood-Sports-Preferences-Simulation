package edu.iastate.cs2280.hw1;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;

/**
 * JUnit 5 test for Football household.
 * @author Vignan Karthikeya
 */
public class FootballTest {
    @Test
    public void testToString() {
        NeighborhoodGrid grid = new NeighborhoodGrid(1);
        Football f = new Football(grid, 0, 0, 1);
        assertEquals("F1 ", f.toString());
    }

    @Test
    public void testGetPreference() {
        NeighborhoodGrid grid = new NeighborhoodGrid(1);
        Football f = new Football(grid, 0, 0, 2);
        assertEquals(Sports.FOOTBALL, f.getPreference());
    }

    @Test
    public void testGetInterest() {
        NeighborhoodGrid grid = new NeighborhoodGrid(1);
        Football f = new Football(grid, 0, 0, 0);
        assertEquals(0, f.getInterest());
    }
}
