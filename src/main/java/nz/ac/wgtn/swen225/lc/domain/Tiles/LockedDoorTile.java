package nz.ac.wgtn.swen225.lc.domain.Tiles;

import nz.ac.wgtn.swen225.lc.domain.Chap;
import nz.ac.wgtn.swen225.lc.domain.Colour;
import nz.ac.wgtn.swen225.lc.domain.Maze;

public class LockedDoorTile extends Tile{

	private final Colour colour;
	public LockedDoorTile(Colour colour) {
		super(false);
		this.colour = colour;
	}
	
	@Override
	public boolean isWalkable(Chap chap) {
		return chap.getInventory().hasKey(colour);
	}

	@Override
	public void interact(Chap chap, Maze maze, int x, int y) {
		if(chap.getInventory().hasKey(colour)) {
			maze.setTile(x, y, new FreeTile());
		}
	}

	@Override
	public char symbol() {return 'D';}
	
	public Colour getDoorColour() {return colour;}
	
	public String toString() {return "LockedDoorTile["+colour+"]";}
}
