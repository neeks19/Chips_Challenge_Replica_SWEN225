package nz.ac.wgtn.swen225.lc.domain.Tiles;

import nz.ac.wgtn.swen225.lc.domain.Chap;

public class WallTile extends Tile{
	public WallTile(int x, int y) {super(x, y, false);}
	
	@Override
    public void interact(Chap chap) {
        throw new IllegalArgumentException("Chap cannot stand on wall");
    }
}
