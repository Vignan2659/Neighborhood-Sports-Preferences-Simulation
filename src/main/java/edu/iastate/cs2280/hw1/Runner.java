package edu.iastate.cs2280.hw1;

public class Runner {
    public static void main(String[] args) {
        NeighborhoodGrid grid = new NeighborhoodGrid(8);   // 8x8 grid
        grid.randomInit();
        System.out.println(grid.toString());
        grid.write("out.txt");
    }
}
