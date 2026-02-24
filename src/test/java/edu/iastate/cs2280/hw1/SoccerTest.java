package edu.iastate.cs2280.hw1;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;

/**
 * JUnit 5 test for Soccer household.
 * @author Vignan Karthikeya
 */
public class SoccerTest {
    @Test
    public void testToString() {
        NeighborhoodGrid grid = new NeighborhoodGrid(1);
        Soccer s = new Soccer(grid, 0, 0, 0);
        assertEquals("S0 ", s.toString());
    }

    @Test
    public void testGetPreference() {
        NeighborhoodGrid grid = new NeighborhoodGrid(1);
        Soccer s = new Soccer(grid, 0, 0, 2);
        assertEquals(Sports.SOCCER, s.getPreference());
    }

    @Test
    public void testGetInterest() {
        NeighborhoodGrid grid = new NeighborhoodGrid(1);
        Soccer s = new Soccer(grid, 0, 0, 3);
        assertEquals(3, s.getInterest());
    }
}
