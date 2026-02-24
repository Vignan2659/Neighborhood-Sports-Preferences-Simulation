package edu.iastate.cs2280.hw1;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;

/**
 * JUnit 5 test for Rugby household.
 * @author Vignan Karthikeya
 */
public class RugbyTest {
    @Test
    public void testToString() {
        NeighborhoodGrid grid = new NeighborhoodGrid(1);
        Rugby r = new Rugby(grid, 0, 0, 2);
        assertEquals("R2 ", r.toString());
    }

    @Test
    public void testGetPreference() {
        NeighborhoodGrid grid = new NeighborhoodGrid(1);
        Rugby r = new Rugby(grid, 0, 0, 3);
        assertEquals(Sports.RUGBY, r.getPreference());
    }

    @Test
    public void testGetInterest() {
        NeighborhoodGrid grid = new NeighborhoodGrid(1);
        Rugby r = new Rugby(grid, 0, 0, 1);
        assertEquals(1, r.getInterest());
    }
}
