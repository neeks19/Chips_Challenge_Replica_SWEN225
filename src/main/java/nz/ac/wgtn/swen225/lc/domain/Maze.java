package nz.ac.wgtn.swen225.lc.domain;

import nz.ac.wgtn.swen225.lc.domain.Tiles.Tile;


public class Maze {
    private final Tile[][] grid;
    private final int numberOfChips;

    public Maze(int rows, int cols, int numberOfChips) {
        this.grid = new Tile[rows][cols];
        this.numberOfChips = numberOfChips;
    }

    public Tile getTile(int row, int col) {
        return grid[row][col];
    }
    
    public void setTile(int row, int col, Tile tile) {
    	grid[row][col] = tile; 
    }

    public Tile[][] getMaze() {return grid;}
    
    public int mazeChipCount() {return numberOfChips;}

}