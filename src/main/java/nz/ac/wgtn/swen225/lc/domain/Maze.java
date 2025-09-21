package nz.ac.wgtn.swen225.lc.domain;

import java.util.Arrays;
import java.util.Objects;

import nz.ac.wgtn.swen225.lc.domain.Tiles.FreeTile;
import nz.ac.wgtn.swen225.lc.domain.Tiles.Tile;
import nz.ac.wgtn.swen225.lc.domain.Tiles.TreasureTile;


public class Maze {
    private final Tile[][] grid;
    private final int numberOfChips;
    /*TODO Fix constructor to either generate a maze
     * with tiles, or remove it entirely*/ 
    public Maze(int cols, int rows, int numberOfChips) {
    	checkMazeBounds(cols, rows, numberOfChips);
        this.grid = new Tile[rows][cols];
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                grid[r][c] = new FreeTile();
            }
        }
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

    public Tile getTile(int col, int row) {
    	checkBounds(col, row);
        return grid[row][col];
    }
    
    public void setTile(int col, int row, Tile tile) {
    	checkBounds(col, row);
    	grid[row][col] = tile; 
    }
    
    public int getCols() {return grid[0].length;}
    public int getRows() {return grid.length;}
    public int initialNumberOfChips() {return numberOfChips;}
    /**
     * Counts chips on board
     * @return number of chips on board
     */
    public int countChips() {
    	return (int) Arrays.stream(grid)
                .flatMap(Arrays::stream)
                .filter(t -> t instanceof TreasureTile)
                .count();
    }
    
    public String toString() {
    	StringBuilder sb = new StringBuilder();
        for (Tile[] row : grid) {
            for (Tile t : row) {
                sb.append(t == null ? '.' : t.symbol());
            }
            sb.append("\n");
        }
        return sb.toString();
    }
    
    public int getCollectedChips() {
        return numberOfChips - countChips();
    }
    
    
    public void checkBounds(int col, int row) {
        if (col < 0 || col >= getCols() || row < 0 || row >= getRows()) {
            throw new IllegalArgumentException("Invalid position: (" + col + "," + row + ")");
        }
    }
    
    private void checkMazeBounds(int cols, int rows, int numberOfChips) {
    	if(cols <= 0 || rows <= 0 || numberOfChips < 0) {
    		throw new IllegalArgumentException("Invalid parameters!");
    	}
    }
    
    private void checkMazeBounds(Tile[][] grid) {
    	if (grid == null || grid.length == 0 || grid[0].length == 0 
    		|| !Arrays.stream(grid).allMatch(r -> r.length == grid[0].length)) {
            throw new IllegalArgumentException("Invalid grid dimensions!");
        }
    	
    	boolean hasNull = Arrays.stream(grid)
                .flatMap(Arrays::stream)
                .anyMatch(Objects::isNull);

    	if (hasNull) {
    		throw new IllegalArgumentException("Grid contains uninitialised (null) tiles!");
    	}
    }
}