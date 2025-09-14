package nz.ac.wgtn.swen225.lc.domain.Tiles;

import nz.ac.wgtn.swen225.lc.domain.Chap;

public class FreeTile extends Tile{
	FreeTile(int x, int y, boolean walkable){
		super(x, y, true);
	}
	
	@Override
	public void interact(Chap chap) {}

}
