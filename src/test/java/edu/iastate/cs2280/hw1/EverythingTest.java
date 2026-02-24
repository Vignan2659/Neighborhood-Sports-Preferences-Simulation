package edu.iastate.cs2280.hw1;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;

/**
 * JUnit 5 test for Everything household.
 * @author Shiva Manish
 */
public class EverythingTest {
    @Test
    public void testToString() {
        NeighborhoodGrid grid = new NeighborhoodGrid(1);
        Everything e = new Everything(grid, 0, 0);
        assertEquals("E  ", e.toString());
    }

    @Test
    public void testGetPreference() {
        NeighborhoodGrid grid = new NeighborhoodGrid(1);
        Everything e = new Everything(grid, 0, 0);
        assertEquals(Sports.EVERYTHING, e.getPreference());
    }
}
