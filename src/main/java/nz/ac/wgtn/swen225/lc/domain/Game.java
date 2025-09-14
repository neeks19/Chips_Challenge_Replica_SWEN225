package nz.ac.wgtn.swen225.lc.domain;

import nz.ac.wgtn.swen225.lc.domain.Tiles.ExitTile;
import nz.ac.wgtn.swen225.lc.domain.Tiles.Tile;

public class Game {
    private Maze maze;
    private Chap chap;

    public boolean isLevelComplete() {
        return collectedAllTreasures() && onExit();
    }
    
    public Maze getGameMaze() {return maze;}
    
    public int totalTreasuresCount() {return maze.mazeChipCount();}
    
    private boolean collectedAllTreasures() {
    	return chap.getInventory().collectedChipCount() == maze.mazeChipCount();
    }
    
    private boolean onExit() {
    	Tile current = maze.getTile(chap.getX(), chap.getY());
    	return current instanceof ExitTile;
    }
}
