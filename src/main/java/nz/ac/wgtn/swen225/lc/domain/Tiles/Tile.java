	package nz.ac.wgtn.swen225.lc.domain.Tiles;
	
	import nz.ac.wgtn.swen225.lc.domain.Chap;
import nz.ac.wgtn.swen225.lc.domain.Maze;
	
	public abstract class Tile {
		private boolean walkable;
		
		public Tile(boolean walkable) {
			this.walkable = walkable;
		}
		
		public boolean isWalkable(Chap chap) {return walkable;}
		
		public abstract char symbol();
		
		public abstract void interact(Chap chap, Maze maze, int x, int y);
		
		public boolean isExit() {return false;}
		
	}
