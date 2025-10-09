package nz.ac.wgtn.swen225.lc.domain.Tiles;

import nz.ac.wgtn.swen225.lc.domain.Actor;
import nz.ac.wgtn.swen225.lc.domain.Maze;

/**
 * A tile that cannot be passed through, walked on by actors or player.
 */
public class WallTile extends Tile {
  /**
   * Create a new wall, that cannot be walked or passed through.
   */
  public WallTile() {
    super(false);
  }

  @Override
  public void interact(Actor actor, Maze maze, int x, int y) {
    throw new IllegalStateException("Chap cannot stand on wall");
  }

  @Override
  public char symbol() {
    return 'W';
  }
  /**
   * Formats wall tile into string.
   * @return String Formatted string of wall tile.
   */
  
  public String toString() {
    return "WallTile";
  }
}
