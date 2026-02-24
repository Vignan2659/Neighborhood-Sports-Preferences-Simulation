package edu.iastate.cs2280.hw1;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;

/**
 * JUnit 5 test for Nothing household.
 * @author Vignan Karthikeya
 */
public class NothingTest {
    @Test
    public void testToString() {
        NeighborhoodGrid grid = new NeighborhoodGrid(1);
        Nothing n = new Nothing(grid, 0, 0);
        assertEquals("N  ", n.toString());
    }

    @Test
    public void testGetPreference() {
        NeighborhoodGrid grid = new NeighborhoodGrid(1);
        Nothing n = new Nothing(grid, 0, 0);
        assertEquals(Sports.NOTHING, n.getPreference());
    }
}
