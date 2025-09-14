package nz.ac.wgtn.swen225.lc.domain.Tiles;

import nz.ac.wgtn.swen225.lc.domain.Chap;
import nz.ac.wgtn.swen225.lc.domain.Key;

public class KeyTile extends Tile{
	private final Key key;
	
	public KeyTile(int x, int y, Key key) {
		super(x, y, true);
		this.key = key;
	}

	@Override
	public void interact(Chap chap) {
		chap.getInventory().addKey(key);
	}
	
}
