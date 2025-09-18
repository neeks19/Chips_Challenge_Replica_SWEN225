package nz.ac.wgtn.swen225.lc.domain;

public class Game {
    private Maze maze;
    private Chap chap;

    public Game(Maze maze, Chap chap) {
    	this.maze = maze;
    	this.chap = chap;
    	chap.setGame(this);
    }
    
    public void completeLevel() {
    	System.out.println("Level Complete!");
    }
    
    public boolean isLevelComplete() {
        return collectedAllTreasures() && onExit();
    }
    
    private boolean onExit() {
    	return maze.getTile(chap.getX(), chap.getY()).isExit();
    }
    
    private boolean collectedAllTreasures() {
    	return chap.getInventory().hasAllChips(maze.countChips());
    }
    
    public Chap getChap() {return chap;}
    
    public void setChap(Chap chap) {this.chap = chap;}
    
    public Maze getGameMaze() {return maze;}
    
    public void setGameMaze(Maze maze) {this.maze = maze;}
}
