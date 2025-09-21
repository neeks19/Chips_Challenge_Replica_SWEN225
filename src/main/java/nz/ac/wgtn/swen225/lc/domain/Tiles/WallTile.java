package nz.ac.wgtn.swen225.lc.domain.Tiles;

import nz.ac.wgtn.swen225.lc.domain.Chap;
import nz.ac.wgtn.swen225.lc.domain.Maze;

public class WallTile extends Tile{
	public WallTile() {super(false);}
	
	@Override
    public void interact(Chap chap, Maze maze, int x, int y) {
        throw new IllegalArgumentException("Chap cannot stand on wall");
    }

	@Override
	public char symbol() {return 'W';}
	
	public String toString() {return "WallTile";}
}
