package nz.ac.wgtn.swen225.lc.domain.Tiles;

import nz.ac.wgtn.swen225.lc.domain.Chap;

public class ExitTile extends Tile{

	public ExitTile(int x, int y, boolean walkable) {
		super(x, y, true);
	}

	@Override
	public void interact(Chap chap) {
		if(chap.getInventory().collectedChipCount() == chap.getGame().totalTreasuresCount()) {
			System.out.println("Level Complete!");
		}
		System.out.println("You need more chips!");
	}

}
