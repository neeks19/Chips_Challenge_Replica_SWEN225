package nz.ac.wgtn.swen225.lc.domain.Tiles;

import nz.ac.wgtn.swen225.lc.domain.Actor;
import nz.ac.wgtn.swen225.lc.domain.Chap;
import nz.ac.wgtn.swen225.lc.domain.Maze;
import nz.ac.wgtn.swen225.lc.domain.SoundEventListener;
import nz.ac.wgtn.swen225.lc.renderer.SoundManager;

public class TreasureTile extends Tile{
	
	public TreasureTile() {super(true);}
	
	@Override
	public void interact(Actor actor, Maze maze, int x, int y) {
		if(actor instanceof Chap chap) {
			chap.getInventory().addChip();
			SoundEventListener listener = chap.getMaze().getSoundEventListener();

			if(listener != null) listener.playPickup();
			maze.setTile(x, y, new FreeTile());
		}
	}

	@Override
	public char symbol() {return '*';}
	
	public String toString() {return "TreasureTile";}
}
