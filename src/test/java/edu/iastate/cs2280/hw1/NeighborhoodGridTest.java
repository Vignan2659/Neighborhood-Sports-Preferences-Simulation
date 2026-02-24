package edu.iastate.cs2280.hw1;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.Test;

/**
 * JUnit 5 test for NeighborhoodGrid logic.
 * @author Vignan Karthikeya
 */
public class NeighborhoodGridTest {
    @Test
    public void testRandomInitAndToString() {
        NeighborhoodGrid grid = new NeighborhoodGrid(3);
        grid.randomInit();
        String out = grid.toString();
        assertEquals(3, out.split("\n").length); // 3 rows
        assertTrue(out.matches("([A-Z0-9 ]{3}){3}\n([A-Z0-9 ]{3}){3}\n([A-Z0-9 ]{3}){3}\n?"));
    }

    @Test
    public void testWriteAndFileInput() {
        NeighborhoodGrid grid = new NeighborhoodGrid(2);
        grid.grid[0][0] = new Baseball(grid, 0, 0, 2);
        grid.grid[0][1] = new Soccer(grid, 0, 1, 1);
        grid.grid[1][0] = new Nothing(grid, 1, 0);
        grid.grid[1][1] = new Everything(grid, 1, 1);
        String fname = "testgrid.txt";
        grid.write(fname);
        NeighborhoodGrid loaded = new NeighborhoodGrid(fname);
        assertEquals(grid.toString(), loaded.toString());
        new java.io.File(fname).delete();
    }
}
