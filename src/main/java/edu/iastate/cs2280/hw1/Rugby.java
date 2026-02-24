package edu.iastate.cs2280.hw1;

/**
 * Represents a household interested in Rugby.
 * @author Vignan Karthikeya
 */
public class Rugby extends SportsHouseholds {
    public Rugby(NeighborhoodGrid grid, int row, int col, int interestLevel) {
        super(grid, row, col, interestLevel);
    }

    @Override
    public Sports getPreference() {
        return Sports.RUGBY;
    }

    @Override
    public Household next(NeighborhoodGrid newGrid, int month) {
        int[] members = createSurveyArray();
        survey(members);

        if (interestLevel >= MAX_INTEREST) {
            return new Nothing(newGrid, row, column);
        }

        if (count(Sports.FOOTBALL, members) + count(Sports.SOCCER, members) >= 8) {
            return new Soccer(newGrid, row, column, 2);
        }

        if (count(Sports.BASEBALL, members) > 2 * count(Sports.BASKETBALL, members)) {
            return new Baseball(newGrid, row, column, 4);
        }

        if (count(Sports.RUGBY, members) < 2) {
            return new Football(newGrid, row, column, 0);
        }

        int newInterest = Math.min(interestLevel + 1, MAX_INTEREST);
        return new Rugby(newGrid, row, column, newInterest);
    }

    @Override
    public String toString() {
        return "R" + interestLevel + " ";
    }
}
