package nz.ac.wgtn.swen225.lc.domain.Tiles;

import nz.ac.wgtn.swen225.lc.domain.Actor;
import nz.ac.wgtn.swen225.lc.domain.Chap;
import nz.ac.wgtn.swen225.lc.domain.Maze;

public class TreasureTile extends Tile{
	
	public TreasureTile() {super(true);}
	
	@Override
	public void interact(Actor actor, Maze maze, int x, int y) {
		if(actor instanceof Chap chap) {
			chap.getInventory().addChip();
			maze.setTile(x, y, new FreeTile());
		}
	}

	@Override
	public char symbol() {return '*';}
	
	public String toString() {return "TreasureTile";}
}
