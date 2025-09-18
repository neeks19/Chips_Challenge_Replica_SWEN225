package nz.ac.wgtn.swen225.lc.domain.Tiles;

import nz.ac.wgtn.swen225.lc.domain.Chap;

public abstract class Tile {
	private final int x;
	private final int y;
	private boolean walkable;
	
	public Tile(int x, int y, boolean walkable) {
		this.x = x;
		this.y = y;
		this.walkable = walkable;
	}
	
	public int getX() {return x;}
	public int getY() {return y;}
	public boolean isWalkable(Chap chap) {return walkable;}
	
	public abstract void interact(Chap chap);
	
	public boolean isExit() {return false;}
	
}
