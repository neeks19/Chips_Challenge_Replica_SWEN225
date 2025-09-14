package nz.ac.wgtn.swen225.lc.domain.Tiles;

import nz.ac.wgtn.swen225.lc.domain.Chap;
import nz.ac.wgtn.swen225.lc.domain.Maze;

public class TreasureTile extends Tile{
	
	public TreasureTile(int x, int y) {super(x, y, true);}
	
	@Override
	public void interact(Chap chap) {
		chap.getInventory().addChip();
		Maze maze = chap.getGame().getGameMaze();
		maze.setTile(getX(), getY(), new FreeTile(getX(), getY(), true));
	}

	@Override
	public boolean isWalkable(Chap chap) {return true;}
}
