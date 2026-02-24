package edu.iastate.cs2280.hw1;

import java.util.Scanner;

/**
 * Main simulation class for the neighborhood sports interest grid.
 * Handles menu, simulation loop, and user interaction.
 * @author Vignan Karthikeya
 */
public class Neighborhood {
    /**
     * Updates the grid for the next month by applying each household's next() rule.
     */
    public static void updateGrid(NeighborhoodGrid oldGrid, NeighborhoodGrid newGrid, int currentMonth) {
        int size = oldGrid.getSize();
        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                Household current = oldGrid.grid[i][j];
                Household nextHouse = current.next(newGrid, currentMonth);
                newGrid.grid[i][j] = nextHouse;
            }
        }
    }

    /**
     * Main menu and simulation loop.
     */
    public static void main(String[] args) {
        System.out.println("Neighborhood Sports Preferences");
        System.out.println("================================");
        System.out.println("Keys: 1 (random grid); 2 (file input); 3 (exit)");
        System.out.println();

        try (Scanner sc = new Scanner(System.in)) {
            int simulationNumber = 1;
            while (true) {
                System.out.print("Simulation Number " + simulationNumber + ": ");
                if (!sc.hasNextInt()) {
                    break;
                }
                int choice = sc.nextInt();

                switch (choice) {
                    case 1 -> {
                        System.out.println("Random grid");
                        System.out.print("Enter grid width: ");
                        int size = sc.nextInt();
                        System.out.print("Enter the number of months: ");
                        int months = sc.nextInt();
                        System.out.println();
                        NeighborhoodGrid grid = new NeighborhoodGrid(size);
                        grid.randomInit();
                        runSimulation(grid, months);
                        simulationNumber++;
                    }
                    case 2 -> {
                        System.out.println("Grid input from a file");
                        System.out.print("File name: ");
                        String fname = sc.next();
                        System.out.print("Enter the number of months: ");
                        int months = sc.nextInt();
                        System.out.println();
                        NeighborhoodGrid grid = new NeighborhoodGrid(fname);
                        runSimulation(grid, months);
                        simulationNumber++;
                    }
                    case 3 -> {
                        System.out.println("Exit");
                        return;
                    }
                    default -> {
                        System.out.println("Invalid choice");
                        continue;
                    }
                }

                System.out.println("Keys: 1 (random grid); 2 (file input); 3 (exit)");
                System.out.println();
            }
        }
    }

    private static void runSimulation(NeighborhoodGrid grid, int months) {
        System.out.println("Initial grid:");
        System.out.println();
        System.out.print(grid);
        System.out.println();

        int currentMonth = 0;
        for (int m = 1; m <= months; m++) {
            NeighborhoodGrid newGrid = new NeighborhoodGrid(grid.getSize());
            updateGrid(grid, newGrid, currentMonth);
            grid = newGrid;
            currentMonth++;

            System.out.println("Updated grid for " + m + ":");
            System.out.println();
            System.out.print(grid);
            System.out.println();
        }

        System.out.println("Final grid:");
        System.out.println();
        System.out.print(grid);
        System.out.println();
    }
}
