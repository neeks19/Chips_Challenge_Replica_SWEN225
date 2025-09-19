package nz.ac.wgtn.swen225.lc.domain.Tiles;

import nz.ac.wgtn.swen225.lc.domain.Chap;
import nz.ac.wgtn.swen225.lc.domain.Maze;

public class LockedDoorTile extends Tile{

	private final String colour;
	public LockedDoorTile(String colour) {
		super(false);
		this.colour = colour;
	}

	@Override
	public void interact(Chap chap, Maze maze, int x, int y) {
		if(chap.getInventory().hasKey(colour)) {
			maze.setTile(x, y, new FreeTile());
		}
	}
	
}
