	package nz.ac.wgtn.swen225.lc.domain.Tiles;
	
	import nz.ac.wgtn.swen225.lc.domain.Actor;
import nz.ac.wgtn.swen225.lc.domain.Maze;
	
	public abstract class Tile {
		private boolean walkable;
		
		public Tile(boolean walkable) {
			this.walkable = walkable;
		}
		
		public boolean isWalkable(Actor actor) {return walkable;}
		
		public abstract char symbol();
		
		public abstract void interact(Actor actor, Maze maze, int x, int y);
		
		public boolean isExit() {return false;}
		
	}
