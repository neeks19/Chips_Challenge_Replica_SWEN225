package nz.ac.wgtn.swen225.lc.domain.Tiles;

import nz.ac.wgtn.swen225.lc.domain.Chap;
import nz.ac.wgtn.swen225.lc.domain.Maze;

public class ExitTile extends Tile{

	public ExitTile() {super(true);}

	@Override
	public void interact(Chap chap, Maze maze, int x, int y) {
		System.out.println("Level Finished!");
	}
	
	@Override
	public boolean isExit() {return true;}

	@Override
	public char symbol() {return 'X';}
	
	public String toString() {return "ExitTile";}

}
