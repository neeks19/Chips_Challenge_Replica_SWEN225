package nz.ac.wgtn.swen225.lc.domain.Tiles;

import nz.ac.wgtn.swen225.lc.domain.Actor;
import nz.ac.wgtn.swen225.lc.domain.Maze;

/**
 * A tile that specifies the outside bounds of the maze
 */
public class VoidTile extends Tile {

  /**
   * Creates a new void tile, which cannot be walked on by actors or player
   */
  public VoidTile() {
    super(false);
  }

  @Override
  public char symbol() {
    return 'V';
  }

  @Override
  public void interact(Actor actor, Maze maze, int x, int y) {
    throw new IllegalStateException("Chap cannot be in void");
  }

  public String toString() {
    return "VoidTile";
  }
}
