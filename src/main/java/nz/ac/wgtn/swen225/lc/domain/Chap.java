package nz.ac.wgtn.swen225.lc.domain;

import nz.ac.wgtn.swen225.lc.domain.Tiles.Tile;

public class Chap extends Actor {
    private final Inventory inventory = new Inventory();

    public Chap(int x, int y) {
		super(x, y);
    }

    @Override
    public boolean move(Direction dir, Maze m) {
    	if (dir == null) {
            throw new IllegalArgumentException("Direction cannot be null");
        }
    	int newX = getX() + dir.dx();
    	int newY = getY() + dir.dy();
    	
    	m.checkBounds(newX, newY);

        Tile tile = m.getTile(newX,newY);

        if (tile.isWalkable(this)) return false;
        
        tile.interact(this, m, newX, newY);
        setPos(newX,newY);
        return true;
    }

    public Inventory getInventory() {return inventory;}
}
