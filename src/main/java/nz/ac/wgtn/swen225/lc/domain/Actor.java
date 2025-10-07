package nz.ac.wgtn.swen225.lc.domain;

import nz.ac.wgtn.swen225.lc.domain.Tiles.Tile;

public abstract class Actor {
    private int x;
    private int y;
    private Direction facing = Direction.UP;

    public Actor(int x, int y) {
        this.x = x;
        this.y = y;
    }
    
    public Direction getFacing() {
        return facing;
    }

    public void setFacing(Direction dir) {
        if(dir != null) this.facing = dir;
    }
    
    public void chasePlayer(Chap player, Maze maze) {}

    public int getX() { return x; }
    public int getY() { return y; }
    
    public String toString() {return "Actor[x="+getX()+",y="+getY()+"]";}

    public void setPos(int x, int y) { this.x = x; this.y =y; }
    
    public boolean move(Direction dir, Maze m) {
    	if (dir == null) {
            throw new IllegalStateException("Direction cannot be null");
        }
    	
    	setFacing(dir);
    	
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
        System.out.printf("%s moved to (%d,%d)%n",getClass().getSimpleName(), getX(), getY());
        tile.interact(this, m, newX, newY);
        return true;
    }
}