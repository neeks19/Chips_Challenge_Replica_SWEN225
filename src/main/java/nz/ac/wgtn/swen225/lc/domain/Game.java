package nz.ac.wgtn.swen225.lc.domain;

import java.util.List;

public class Game {
    private Maze maze;
    private Chap chap;
    private List<Enemy> enemies; 
    private SoundEventListener soundListener;
    //Temporary Constructor
    public Game() {
    	this.maze = new Maze(9,9,10);
    	this.chap = new Chap(2,3,maze, new Inventory());
    	this.enemies = List.of(new Enemy(5,7, "Chaser"));
    }
    //Use this constructor
    public Game(Maze maze, Chap chap) {
    	maze.checkBounds(chap.getX(), chap.getY());
    	this.maze = maze;
    	this.chap = chap;
    	this.enemies = List.of(new Enemy(5,7, "Chaser"));
    }
    
    public void setSoundEventListener(SoundEventListener listener) {
        this.soundListener = listener;
    }

    public SoundEventListener getSoundListener() {
        return soundListener;
    }
    
    public boolean isLevelComplete() {
        return collectedAllTreasures() && onExit();
    }
    
    private boolean onExit() {
    	return maze.getTile(chap.getX(), chap.getY()).isExit();
    }
    
    private boolean collectedAllTreasures() {
    	return chap.getInventory().hasAllChips(maze.initialNumberOfChips());
    }
    
    /*public void moveEnemies() {
    	for(Enemy e : enemies) {
    		e.chasePlayer(chap,maze);
    		if(checkCollision(chap, e)) {
    			System.exit(0);
    		}
    	}
    }*/
    
    public boolean checkCollision(Actor a1, Actor a2) {
    	return a1.getX() == a2.getX() && a1.getY() == a2.getY(); 
    }
    
    public List<Enemy> getEnemies(){return enemies;}
    
    public Chap getChap() {return chap;}
    
    public void setChap(Chap chap) {this.chap = chap;}
    
    public Maze getGameMaze() {return maze;}
    
    public void setGameMaze(Maze maze) {this.maze = maze;}
    
    public String toString() {return "Game[\n"+maze+","+chap+"]";}
}
