package nz.ac.wgtn.swen225.lc.domain;

import nz.ac.wgtn.swen225.lc.domain.Tiles.Tile;
import nz.ac.wgtn.swen225.lc.domain.Tiles.TreasureTile;


public class Maze {
    private final Tile[][] grid;
    private final int numberOfChips;

    public Maze(int rows, int cols, int numberOfChips) {
        this.grid = new Tile[rows][cols];
        this.numberOfChips = numberOfChips;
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
    	int count = 0;
        for (Tile[] row : grid) {
            for (Tile t : row) {
                if (t instanceof TreasureTile chip && !chip.isCollected()) {
                    count++;
                }
            }
        }
        return count;
    }
    
    private void checkBounds(int row, int col) {
        if (row < 0 || row >= getRows() || col < 0 || col >= getCols()) {
            throw new IndexOutOfBoundsException("Invalid position: (" + row + "," + col + ")");
        }
    }

}