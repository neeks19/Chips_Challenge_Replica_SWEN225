package nz.ac.wgtn.swen225.lc.domain.Tiles;

import nz.ac.wgtn.swen225.lc.domain.Chap;
import nz.ac.wgtn.swen225.lc.domain.Maze;

public class ExitLockTile extends Tile{

	public ExitLockTile() {super(false);}

	@Override
	public void interact(Chap chap, Maze maze, int x, int y) {
		if(chap.getInventory().hasAllChips(maze.countChips())) {
			System.out.println("Level Complete!");
		}
		System.out.println("You need more chips!");
	}

	@Override
	public char symbol() {return 'L';}
	
	public String toString() {return "ExitLockTile";}

}
