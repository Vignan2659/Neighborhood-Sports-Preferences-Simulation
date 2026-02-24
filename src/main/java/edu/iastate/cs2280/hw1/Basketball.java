package edu.iastate.cs2280.hw1;

/**
 * Represents a household interested in Basketball.
 * @author Vignan Karthikeya
 */
public class Basketball extends SportsHouseholds {
    public Basketball(NeighborhoodGrid grid, int row, int col, int interestLevel) {
        super(grid, row, col, interestLevel);
    }

    @Override
    public Sports getPreference() {
        return Sports.BASKETBALL;
    }

    @Override
    public Household next(NeighborhoodGrid newGrid, int month) {
        int[] members = createSurveyArray();
        survey(members);

        if (interestLevel >= MAX_INTEREST) {
            return new Nothing(newGrid, row, column);
        }

        if (count(Sports.FOOTBALL, members) > 5) {
            return new Football(newGrid, row, column, 2);
        }

        if (count(Sports.SOCCER, members) >= 2) {
            return new Soccer(newGrid, row, column, 0);
        }

        if (count(Sports.BASKETBALL, members) < 2) {
            return new Everything(newGrid, row, column);
        }

        if (count(Sports.BASEBALL, members) + count(Sports.BASKETBALL, members)
                + count(Sports.FOOTBALL, members) > 6) {
            return new Everything(newGrid, row, column);
        }

        int newInterest = Math.min(interestLevel + 1, MAX_INTEREST);
        return new Basketball(newGrid, row, column, newInterest);
    }

    @Override
    public String toString() {
        return "B" + interestLevel + " ";
    }
}
