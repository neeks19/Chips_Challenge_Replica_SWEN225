package nz.ac.wgtn.swen225.lc.domain.Tiles;

import nz.ac.wgtn.swen225.lc.domain.Chap;
import nz.ac.wgtn.swen225.lc.domain.Maze;

public class FreeTile extends Tile{
	public FreeTile(){super(true);}
	
	@Override
	public void interact(Chap chap, Maze maze, int x, int y) {}

	@Override
	public char symbol() {return '-';}
	
	public String toString() {return "FreeTile";}

}
