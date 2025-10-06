package nz.ac.wgtn.swen225.lc.domain.Tiles;

import nz.ac.wgtn.swen225.lc.domain.Actor;
import nz.ac.wgtn.swen225.lc.domain.Maze;

public class VoidTile extends Tile {

	public VoidTile() {super(false);}

	@Override
	public char symbol() {return 'v';}

	@Override
	public void interact(Actor actor, Maze maze, int x, int y) {}
	
	public String toString() {return "VoidTile";}
}
