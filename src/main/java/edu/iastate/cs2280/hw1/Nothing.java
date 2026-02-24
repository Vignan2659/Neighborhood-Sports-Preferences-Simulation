package edu.iastate.cs2280.hw1;

/**
 * Represents a household with no interest in any sport (Nothing).
 * @author Vignan Karthikeya
 */
public class Nothing extends Household {
    public Nothing(NeighborhoodGrid grid, int row, int col) {
        super(grid, row, col);
    }

    @Override
    public Sports getPreference() {
        return Sports.NOTHING;
    }

    @Override
    public Household next(NeighborhoodGrid newGrid, int month) {
        int[] members = createSurveyArray();
        survey(members);

        if (count(Sports.SOCCER, members) > 5) {
            return new Soccer(newGrid, row, column, MAX_INTEREST);
        }

        if (count(Sports.FOOTBALL, members) > 4) {
            return new Football(newGrid, row, column, 0);
        }

        if (count(Sports.BASKETBALL, members) > 3) {
            return new Basketball(newGrid, row, column, 0);
        }

        if (count(Sports.BASEBALL, members) > 2) {
            return new Baseball(newGrid, row, column, 0);
        }

        if (count(Sports.RUGBY, members) > 1) {
            return new Rugby(newGrid, row, column, 2);
        }

        if (count(Sports.EVERYTHING, members) > 0) {
            return new Everything(newGrid, row, column);
        }

        return new Nothing(newGrid, row, column);
    }

    @Override
    public String toString() {
        return "N  ";
    }
}
