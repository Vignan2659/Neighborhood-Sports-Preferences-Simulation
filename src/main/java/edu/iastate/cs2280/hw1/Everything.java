package edu.iastate.cs2280.hw1;

/**
 * Represents a household interested in all sports (Everything).
 * @author Vignan Karthikeya
 */
public class Everything extends Household {
    public Everything(NeighborhoodGrid grid, int row, int col) {
        super(grid, row, col);
    }

    @Override
    public Sports getPreference() {
        return Sports.EVERYTHING;
    }

    @Override
    public Household next(NeighborhoodGrid newGrid, int month) {
        int[] members = createSurveyArray();
        survey(members);

        int soccer = count(Sports.SOCCER, members);
        int everything = count(Sports.EVERYTHING, members);
        int football = count(Sports.FOOTBALL, members);
        int nothing = count(Sports.NOTHING, members);
        int rugby = count(Sports.RUGBY, members);

        if (soccer >= 3 * everything) {
            return new Soccer(newGrid, row, column, 3);
        }

        if (football > 3) {
            return new Football(newGrid, row, column, 0);
        }

        if (nothing < football + soccer) {
            return new Basketball(newGrid, row, column, 2);
        }

        if (rugby > everything) {
            return new Rugby(newGrid, row, column, 0);
        }

        return new Everything(newGrid, row, column);
    }

    @Override
    public String toString() {
        return "E  ";
    }
}
