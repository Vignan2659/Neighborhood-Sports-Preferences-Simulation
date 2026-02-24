package edu.iastate.cs2280.hw1;

/**
 * Represents a household interested in Football.
 * @author Vignan Karthikeya
 */
public class Football extends SportsHouseholds {
    public Football(NeighborhoodGrid grid, int row, int col, int interestLevel) {
        super(grid, row, col, interestLevel);
    }

    @Override
    public Sports getPreference() {
        return Sports.FOOTBALL;
    }

    @Override
    public Household next(NeighborhoodGrid newGrid, int month) {
        int[] members = createSurveyArray();
        survey(members);

        int monthOfYear = (month % 12) + 1;
        boolean springMonths = monthOfYear >= 4 && monthOfYear <= 6;
        if (springMonths && (count(Sports.EVERYTHING, members) > 0
                || count(Sports.NOTHING, members) > 0)) {
            int boosted = Math.min(interestLevel + 1, MAX_INTEREST);
            return new Football(newGrid, row, column, boosted);
        }

        if (interestLevel >= MAX_INTEREST) {
            return new Nothing(newGrid, row, column);
        }

        int teamSports = count(Sports.BASEBALL, members) + count(Sports.BASKETBALL, members)
                + count(Sports.FOOTBALL, members);
        if (teamSports > 7) {
            return new Everything(newGrid, row, column);
        }

        if (count(Sports.BASKETBALL, members) > 3) {
            return new Basketball(newGrid, row, column, 0);
        }

        if (count(Sports.FOOTBALL, members) < 2) {
            return new Baseball(newGrid, row, column, 0);
        }

        int newInterest = Math.min(interestLevel + 1, MAX_INTEREST);
        return new Football(newGrid, row, column, newInterest);
    }

    @Override
    public String toString() {
        return "F" + interestLevel + " ";
    }
}
