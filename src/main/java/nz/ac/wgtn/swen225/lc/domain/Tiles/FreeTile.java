package nz.ac.wgtn.swen225.lc.domain.Tiles;

import java.awt.Point;
import nz.ac.wgtn.swen225.lc.domain.Chap;
import nz.ac.wgtn.swen225.lc.domain.Game;

public class FreeTile extends Tile{
	FreeTile(Point pos){
		super(pos);
	}
	
	@Override
	public void interact(Chap chap, Game game) {}
}
