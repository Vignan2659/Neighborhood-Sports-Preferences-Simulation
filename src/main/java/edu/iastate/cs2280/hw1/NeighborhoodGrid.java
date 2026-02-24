package edu.iastate.cs2280.hw1;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Random;
import java.util.Scanner;

/**
 * Represents the grid of households in the neighborhood simulation.
 * Handles construction, random initialization, string output, and file writing.
 * @author Vignan Karthikeya
 */
public class NeighborhoodGrid {
    private int size;
    protected Household[][] grid;

    // Constructor for empty grid
    public NeighborhoodGrid(int size) {
        this.size = size;
        this.grid = new Household[size][size];
    }

    // Constructor from file
    public NeighborhoodGrid(String inputFileName) {
        try (Scanner sc = new Scanner(new File(inputFileName))) {
            // Count size by first line
            String firstLine = sc.nextLine().trim();
            String[] parts = firstLine.split("\\s+");
            this.size = parts.length;
            this.grid = new Household[size][size];

            // Fill first row
            fillRow(parts, 0);

            int row = 1;
            while (sc.hasNextLine() && row < size) {
                parts = sc.nextLine().trim().split("\\s+");
                fillRow(parts, row);
                row++;
            }
        } catch (FileNotFoundException e) {
            throw new RuntimeException("File not found: " + inputFileName);
        }
    }

    private void fillRow(String[] parts, int row) {
        for (int col = 0; col < size; col++) {
            String token = parts[col];
            char type = token.charAt(0);
            int interest = (token.length() > 1 && Character.isDigit(token.charAt(1))) 
                             ? Character.getNumericValue(token.charAt(1)) : 0;

            switch (type) {
                case 'A' -> grid[row][col] = new Baseball(this, row, col, Math.max(0, interest));
                case 'B' -> grid[row][col] = new Basketball(this, row, col, Math.max(0, interest));
                case 'F' -> grid[row][col] = new Football(this, row, col, Math.max(0, interest));
                case 'R' -> grid[row][col] = new Rugby(this, row, col, Math.max(0, interest));
                case 'S' -> grid[row][col] = new Soccer(this, row, col, Math.max(0, interest));
                case 'E' -> grid[row][col] = new Everything(this, row, col);
                case 'N' -> grid[row][col] = new Nothing(this, row, col);
                default -> throw new IllegalArgumentException("Unknown household type: " + type);
            }
        }
    }

    public int getSize() {
        return size;
    }

    // Random init
    public void randomInit() {
        Random rand = new Random();
        Sports[] sports = Sports.values();
        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                Sports choice = sports[rand.nextInt(sports.length)];
                switch (choice) {
                    case BASEBALL -> grid[i][j] = new Baseball(this, i, j, rand.nextInt(Household.MAX_INTEREST + 1));
                    case BASKETBALL -> grid[i][j] = new Basketball(this, i, j, rand.nextInt(Household.MAX_INTEREST + 1));
                    case FOOTBALL -> grid[i][j] = new Football(this, i, j, rand.nextInt(Household.MAX_INTEREST + 1));
                    case RUGBY -> grid[i][j] = new Rugby(this, i, j, rand.nextInt(Household.MAX_INTEREST + 1));
                    case SOCCER -> grid[i][j] = new Soccer(this, i, j, rand.nextInt(Household.MAX_INTEREST + 1));
                    case EVERYTHING -> grid[i][j] = new Everything(this, i, j);
                    case NOTHING -> grid[i][j] = new Nothing(this, i, j);
                }
            }
        }
    }

    /**
     * Returns a string representation of the grid, each cell 3 chars wide.
     */
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                sb.append(grid[i][j].toString());
            }
            sb.append("\n");
        }
        return sb.toString();
    }

    /**
     * Writes the grid to a file in the same format as toString().
     * @param filename output file name
     */
    public void write(String filename) {
        try (java.io.PrintWriter out = new java.io.PrintWriter(filename)) {
            out.print(this.toString());
        } catch (java.io.IOException e) {
            throw new RuntimeException("Error writing to file: " + filename, e);
        }
    }
}
