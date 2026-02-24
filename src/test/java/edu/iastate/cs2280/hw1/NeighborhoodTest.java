package edu.iastate.cs2280.hw1;

import java.io.ByteArrayInputStream;
import java.io.InputStream;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import org.junit.jupiter.api.Test;

/**
 * JUnit 5 test for Neighborhood simulation menu and update logic.
 * @author Vignan Karthikeya
 */
public class NeighborhoodTest {
    @Test
    public void testUpdateGrid() {
        NeighborhoodGrid grid = new NeighborhoodGrid(2);
        grid.grid[0][0] = new Baseball(grid, 0, 0, 1);
        grid.grid[0][1] = new Soccer(grid, 0, 1, 2);
        grid.grid[1][0] = new Nothing(grid, 1, 0);
        grid.grid[1][1] = new Everything(grid, 1, 1);
        NeighborhoodGrid newGrid = new NeighborhoodGrid(2);
        Neighborhood.updateGrid(grid, newGrid, 0);
        assertNotNull(newGrid.grid[0][0]);
        assertNotNull(newGrid.grid[0][1]);
        assertNotNull(newGrid.grid[1][0]);
        assertNotNull(newGrid.grid[1][1]);
    }

    @Test
    public void testMenuExit() {
        // Test that the main method can be called and exits cleanly
        String input = "3\n";
        InputStream in = new ByteArrayInputStream(input.getBytes());
        System.setIn(in);
        
        // The method should return normally when exit is selected
        Neighborhood.main(new String[]{});
        
        System.setIn(System.in);
    }
}
