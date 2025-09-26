package nz.ac.wgtn.swen225.lc.domain.Tiles;

import nz.ac.wgtn.swen225.lc.domain.Actor;
import nz.ac.wgtn.swen225.lc.domain.Chap;
import nz.ac.wgtn.swen225.lc.domain.Key;
import nz.ac.wgtn.swen225.lc.domain.Maze;

public class KeyTile extends Tile{
	private final Key key;
	
	public KeyTile(Key key) {
		super(true);
		this.key = key;
	}

	@Override
	public void interact(Actor actor, Maze maze, int x, int y) {
		if(actor instanceof Chap chap) {
			chap.getInventory().addKey(key);
			maze.setTile(x, y, new FreeTile());
		}
	}

	@Override
	public char symbol() {return 'K';}
	
	public Key getKey() {return key;}
	
	public String toString() {return "KeyTile["+key+"]";}
	
}
