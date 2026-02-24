package edu.iastate.cs2280.hw1;

/**
 * Represents a household interested in Baseball.
 * @author Vignan Karthikeya
 */
public class Baseball extends SportsHouseholds {
    public Baseball(NeighborhoodGrid grid, int row, int col, int interestLevel) {
        super(grid, row, col, interestLevel);
    }

    @Override
    public Sports getPreference() {
        return Sports.BASEBALL;
    }

    @Override
    public Household next(NeighborhoodGrid newGrid, int month) {
        int[] members = createSurveyArray();
        survey(members);

        if (interestLevel >= MAX_INTEREST) {
            return new Nothing(newGrid, row, column);
        }

        if (count(Sports.SOCCER, members) > 3) {
            return new Soccer(newGrid, row, column, 0);
        }

        if (count(Sports.BASEBALL, members) < 2) {
            return new Rugby(newGrid, row, column, 0);
        }

        if (count(Sports.BASEBALL, members) + count(Sports.SOCCER, members) > 5) {
            return new Nothing(newGrid, row, column);
        }

        if (count(Sports.FOOTBALL, members) > 2 * count(Sports.BASEBALL, members)) {
            return new Football(newGrid, row, column, 0);
        }

        int newInterest = Math.min(interestLevel + 1, MAX_INTEREST);
        return new Baseball(newGrid, row, column, newInterest);
    }

    @Override
    public String toString() {
        return "A" + interestLevel + " ";
    }
}
