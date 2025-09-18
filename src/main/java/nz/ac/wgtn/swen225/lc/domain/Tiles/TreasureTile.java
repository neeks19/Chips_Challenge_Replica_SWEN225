package nz.ac.wgtn.swen225.lc.domain.Tiles;

import nz.ac.wgtn.swen225.lc.domain.Chap;
import nz.ac.wgtn.swen225.lc.domain.Maze;

public class TreasureTile extends Tile{
	private boolean collected = false;
	
	public TreasureTile(int x, int y) {super(x, y, true);}
	
	@Override
	public void interact(Chap chap) {
		if(!collected) {
			chap.getInventory().addChip();
			Maze maze = chap.getGame().getGameMaze();
			maze.setTile(getX(), getY(), new FreeTile(getX(), getY(), true));
			collected = true;
		}
	}
	
	public boolean isCollected() {return collected;}
}
