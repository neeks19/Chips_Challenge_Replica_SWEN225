package nz.ac.wgtn.swen225.lc.domain.Tiles;

import nz.ac.wgtn.swen225.lc.domain.Chap;

public class LockedDoorTile extends Tile{

	private final String colour;
	public LockedDoorTile(int x, int y, boolean walkable, String colour) {
		super(x, y, walkable);
		this.colour = colour;
	}

	@Override
	public void interact(Chap chap) {
		if(chap.getInventory().hasKey(colour)) {
			chap.getGame().getGameMaze().setTile(getX(), getY(), new FreeTile(getX(), getY(), true));
		}
	}
	
}
