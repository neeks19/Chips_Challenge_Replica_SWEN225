package nz.ac.wgtn.swen225.lc.domain;

import nz.ac.wgtn.swen225.lc.domain.Tiles.Tile;

public class Chap extends Actor {
    private final Inventory inventory;
    private transient Maze maze;

    public Chap(int x, int y, Maze maze, Inventory inventory) {
		super(x, y);
		this.maze = maze;
		this.inventory = inventory;
    }
    
    public Maze getMaze() {return maze;}

    @Override
    public boolean move(Direction dir, Maze m) {
    	if (dir == null) {
            throw new IllegalStateException("Direction cannot be null");
        }
    	int newX = getX() + dir.dx();
    	int newY = getY() + dir.dy();
    	
    	if (newX < 0 || newX >= m.getCols()|| newY < 0 || newY >= m.getRows())
            return false;
    	
    
        Tile tile = m.getTile(newX,newY);
        
        
        
        if (!tile.isWalkable(this)) {
        	System.out.printf("Move blocked: %s at (%d,%d)%n", tile.getClass().getSimpleName(), newX, newY);
        	return false;
        }
        setPos(newX,newY);
        System.out.printf("Chap moved to (%d,%d)%n", getX(), getY());
        tile.interact(this, m, newX, newY);
        return true;
    }
    
    public Inventory getInventory() {return inventory;}
    
    public String toString() {return "Chap[x="+getX()+",y="+getY()+","+inventory+"]";}
}
