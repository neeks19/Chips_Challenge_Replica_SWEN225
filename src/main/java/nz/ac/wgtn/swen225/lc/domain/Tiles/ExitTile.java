package nz.ac.wgtn.swen225.lc.domain.Tiles;

import nz.ac.wgtn.swen225.lc.domain.Chap;

public class ExitTile extends Tile{

	public ExitTile(int x, int y, boolean walkable) {
		super(x, y, true);
	}

	@Override
	public void interact(Chap chap) {
		chap.getGame().completeLevel();;
	}
	
	@Override
	public boolean isExit() {return true;}

}
