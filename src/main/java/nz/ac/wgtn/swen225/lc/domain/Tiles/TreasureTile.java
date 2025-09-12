package nz.ac.wgtn.swen225.lc.domain.Tiles;

import nz.ac.wgtn.swen225.lc.domain.Chap;
import nz.ac.wgtn.swen225.lc.domain.Game;
import java.awt.Point;

public class TreasureTile extends Tile{
	private boolean collected = false;
	
	public TreasureTile(Point pos) {super(pos);}
	
	@Override
	public void interact(Chap chap, Game game) {
		if(!collected) {
			collected = true;
			game.collectTreasure();
		}
	}
}
