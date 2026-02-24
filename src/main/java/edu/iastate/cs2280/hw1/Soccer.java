package edu.iastate.cs2280.hw1;

/**
 * Represents a household interested in Soccer.
 * @author Vignan Karthikeya
 */
public class Soccer extends SportsHouseholds {
    public Soccer(NeighborhoodGrid grid, int row, int col, int interestLevel) {
        super(grid, row, col, interestLevel);
    }

    @Override
    public Sports getPreference() {
        return Sports.SOCCER;
    }

    @Override
    public Household next(NeighborhoodGrid newGrid, int month) {
        int[] members = createSurveyArray();
        survey(members);

        if (interestLevel >= MAX_INTEREST) {
            return new Nothing(newGrid, row, column);
        }

        int footballCount = count(Sports.FOOTBALL, members);
        int basketballCount = count(Sports.BASKETBALL, members);
        int soccerCount = count(Sports.SOCCER, members);
        int baseballCount = count(Sports.BASEBALL, members);
        int rugbyCount = count(Sports.RUGBY, members);

        if (footballCount + basketballCount >= soccerCount) {
            return new Everything(newGrid, row, column);
        }

        if (soccerCount > baseballCount + basketballCount + footballCount + rugbyCount) {
            return new Soccer(newGrid, row, column, MAX_INTEREST);
        }

        if (rugbyCount > 4) {
            return new Rugby(newGrid, row, column, 3);
        }

        if (count(Sports.EVERYTHING, members) == 0) {
            return new Nothing(newGrid, row, column);
        }

        int newInterest = Math.min(interestLevel + 1, MAX_INTEREST);
        return new Soccer(newGrid, row, column, newInterest);
    }

    @Override
    public String toString() {
        return "S" + interestLevel + " ";
    }
}
