package nz.ac.wgtn.swen225.lc.domain.Tiles;

import nz.ac.wgtn.swen225.lc.domain.Chap;

public class ExitLockTile extends Tile{

	public ExitLockTile(int x, int y, boolean walkable) {
		super(x, y, false);
	}

	@Override
	public void interact(Chap chap) {
		if(chap.getInventory().hasAllChips(chap.getGame().getGameMaze().countChips())) {
			System.out.println("Level Complete!");
		}
		System.out.println("You need more chips!");
	}

}
