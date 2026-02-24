package edu.iastate.cs2280.hw1;

public abstract class Household {
    protected static final int MAX_INTEREST = 5;
    // Removed static members array - each household should have its own survey array
    protected static final Sports[] SPORTS = Sports.values();

    protected NeighborhoodGrid neighborhoodGrid;
    protected int row;
    protected int column;

    public Household(NeighborhoodGrid grid, int row, int column) {
        this.neighborhoodGrid = grid;
        this.row = row;
        this.column = column;
    }

    /**
     * Counts neighbors (including itself) and fills households[] with counts for each Sports type.
     */
    protected void survey(int[] households) {
        for (int i = 0; i < households.length; i++) {
            households[i] = 0;
        }

        int size = neighborhoodGrid.getSize();
        for (int i = row - 1; i <= row + 1; i++) {
            for (int j = column - 1; j <= column + 1; j++) {
                if (i >= 0 && i < size && j >= 0 && j < size) {
                    Household neighbor = neighborhoodGrid.grid[i][j];
                    if (neighbor != null) {
                        households[neighbor.getPreference().ordinal()]++;
                    }
                }
            }
        }
    }

    /**
     * Creates a new survey array for this household.
     */
    protected int[] createSurveyArray() {
        return new int[Sports.values().length];
    }

    protected int count(Sports sport, int[] households) {
        return households[sport.ordinal()];
    }

    public abstract Sports getPreference();

    public abstract Household next(NeighborhoodGrid newGrid, int month);

    @Override
    public abstract String toString();
}
