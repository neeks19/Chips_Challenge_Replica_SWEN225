package nz.ac.wgtn.swen225.lc.domain.Tiles;

import nz.ac.wgtn.swen225.lc.domain.Chap;
import nz.ac.wgtn.swen225.lc.domain.Maze;

public class TreasureTile extends Tile{
	private boolean collected = false;
	
	public TreasureTile() {super(true);}
	
	@Override
	public void interact(Chap chap, Maze maze, int x, int y) {
		if(!collected) {
			chap.getInventory().addChip();
			maze.setTile(x, y, new FreeTile());
			collected = true;
		}
	}
	
	public boolean isCollected() {return collected;}
}
