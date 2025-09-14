package nz.ac.wgtn.swen225.lc.domain.Tiles;

import nz.ac.wgtn.swen225.lc.domain.Chap;

public class InfoFieldTile extends Tile{

	private final String info;
	public InfoFieldTile(int x, int y, boolean walkable, String info) {
		super(x, y, walkable);
		this.info = info;
	}

	@Override
	public void interact(Chap chap) {
		//Print info using Java Swing
		System.out.println(info);
	}

}
