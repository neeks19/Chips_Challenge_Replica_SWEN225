package nz.ac.wgtn.swen225.lc.domain;

import java.util.Arrays;

import nz.ac.wgtn.swen225.lc.domain.Tiles.Tile;
import nz.ac.wgtn.swen225.lc.domain.Tiles.TreasureTile;


public class Maze {
    private final Tile[][] grid;
    private final int numberOfChips;
    /*TODO Fix constructor to either generate a maze
     * or remove it entirely*/ 
    public Maze(int rows, int cols, int numberOfChips) {
    	checkMazeBounds(rows, cols, numberOfChips);
        this.grid = new Tile[rows][cols];
        this.numberOfChips = numberOfChips;
    }
    /**
     * Constructor for custom grid array
     * @param grid
     */
    public Maze(Tile[][] grid) {
    	checkMazeBounds(grid);
    	// Shallow copy of grid
        this.grid = Arrays.stream(grid)
                .map(Tile[]::clone)
                .toArray(Tile[][]::new);

        // Count TreasureTiles using streams
        this.numberOfChips = countChips();
    }
    
    public Tile[][] getTiles(){
    	return Arrays.stream(grid).map(Tile[]::clone).toArray(Tile[][]::new);
    }

    public Tile getTile(int row, int col) {
    	checkBounds(row, col);
        return grid[row][col];
    }
    
    public void setTile(int row, int col, Tile tile) {
    	checkBounds(row, col);
    	grid[row][col] = tile; 
    }
    
    public int getRows() {return grid.length;}
    public int getCols() {return grid[0].length;}
    public int initialNumberOfChips() {return numberOfChips;}
    /**
     * Counts chips on board
     * @return number of chips on board
     */
    public int countChips() {
    	return (int) Arrays.stream(grid)
                .flatMap(Arrays::stream)
                .filter(t -> t instanceof TreasureTile chip && !chip.isCollected())
                .count();
    }
    
    public int getCollectedChips() {
        return numberOfChips - countChips();
    }
    
    private void checkMazeBounds(int rows, int cols, int numberOfChips) {
    	if(rows <= 0 || cols <= 0 || numberOfChips < 0) {
    		throw new IllegalArgumentException("Invalid parameters!");
    	}
    }
    
    private void checkMazeBounds(Tile[][] grid) {
    	if (grid == null || grid.length == 0 || grid[0].length == 0 
    		|| !Arrays.stream(grid).allMatch(r -> r.length == grid[0].length)) {
            throw new IllegalArgumentException("Invalid grid dimensions!");
        }
    }
    
    
    public void checkBounds(int row, int col) {
        if (row < 0 || row >= getRows() || col < 0 || col >= getCols()) {
            throw new IllegalArgumentException("Invalid position: (" + row + "," + col + ")");
        }
    }

}