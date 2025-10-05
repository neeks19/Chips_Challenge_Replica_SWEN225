package nz.ac.wgtn.swen225.lc.domain;

import java.util.Arrays;
import java.util.Objects;
import java.util.Random;

import nz.ac.wgtn.swen225.lc.domain.Tiles.ExitLockTile;
import nz.ac.wgtn.swen225.lc.domain.Tiles.ExitTile;
import nz.ac.wgtn.swen225.lc.domain.Tiles.FreeTile;
import nz.ac.wgtn.swen225.lc.domain.Tiles.KeyTile;
import nz.ac.wgtn.swen225.lc.domain.Tiles.LockedDoorTile;
import nz.ac.wgtn.swen225.lc.domain.Tiles.Tile;
import nz.ac.wgtn.swen225.lc.domain.Tiles.TreasureTile;
import nz.ac.wgtn.swen225.lc.domain.Tiles.WallTile;
import nz.ac.wgtn.swen225.lc.renderer.SoundManager;


public class Maze {
    private final Tile[][] grid;
    private final int initialNumberOfChips;
    private SoundEventListener soundEventListener;
    /*TODO Fix constructor to either generate a maze
     * with tiles, or remove it entirely*/ 
    public Maze(int cols, int rows, int initialNumberOfChips) {
    	checkMazeBounds(cols, rows, initialNumberOfChips);
        this.grid = new Tile[rows][cols];
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
            	if (r == 0 || r == rows - 1 || c == 0 || c == cols - 1) {
                    grid[r][c] = new WallTile();
                } else {
                    grid[r][c] = new FreeTile(); // inside tiles
                }
            }
        }
        
        this.setTile(2, 2, new KeyTile(new Key(Colour.red)));
        this.setTile(3, 3, new LockedDoorTile(Colour.red));
        this.setTile(4,7, new LockedDoorTile(Colour.blue));
        this.setTile(3, 5, new KeyTile(new Key(Colour.blue)));
        this.setTile(7, 5, new WallTile());
        this.setTile(7, 6, new ExitLockTile());
        this.setTile(6, 7, new WallTile());
        this.setTile(7, 7, new ExitTile());
        this.initialNumberOfChips = initialNumberOfChips;
        
        Random rand = new Random();
        int placed = 0;
        while (placed < initialNumberOfChips) {
            int r = rand.nextInt(rows - 2) + 1; 
            int c = rand.nextInt(cols - 2) + 1; 

            // Only place on FreeTile
            if (grid[r][c] instanceof FreeTile && !(r == 2 && c == 3)) {
                grid[r][c] = new TreasureTile();
                placed++;
            }
        }
    }
    /**
     * Constructor for custom grid array
     * @param grid
     */
    public Maze(Tile[][] grid, int initialNumberOfChips) {
    	checkMazeBounds(grid);
    	// Shallow copy of grid
        this.grid = Arrays.stream(grid)
                .map(Tile[]::clone)
                .toArray(Tile[][]::new);

        // Count TreasureTiles using streams
        this.initialNumberOfChips = initialNumberOfChips;
    }
    
    public void setSoundEventListener(SoundEventListener listener) {
        this.soundEventListener = listener;
    }

    public SoundEventListener getSoundEventListener() {
        return soundEventListener;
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
    public int initialNumberOfChips() {return initialNumberOfChips;}
    
    /**
     * Counts amount of chips on board at the time
     * @return number of chips on board
     */
    public int countCurrentChips() {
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
        return initialNumberOfChips - countCurrentChips();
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