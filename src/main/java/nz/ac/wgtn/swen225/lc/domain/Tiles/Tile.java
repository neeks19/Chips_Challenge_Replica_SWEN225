package nz.ac.wgtn.swen225.lc.domain.Tiles;

import java.awt.Point;
import nz.ac.wgtn.swen225.lc.domain.Chap;
import nz.ac.wgtn.swen225.lc.domain.Game;

public abstract class Tile {
	private final Point position;
	
	public Tile(Point pos) {
		this.position = pos;
	}
	
	public Point getPosition() {return position;}
	
	public abstract void interact(Chap chap, Game game);
}
