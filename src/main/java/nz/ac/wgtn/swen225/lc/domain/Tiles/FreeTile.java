package nz.ac.wgtn.swen225.lc.domain.Tiles;

import nz.ac.wgtn.swen225.lc.domain.Actor;
import nz.ac.wgtn.swen225.lc.domain.Maze;

/**
 * A tile that actors can walk on
 */
public class FreeTile extends Tile {
  /**
   * Create new free tile, that acts as free, movable space in maze
   */
  public FreeTile() {
    super(true);
  }

  @Override
  public void interact(Actor actor, Maze maze, int x, int y) {
  }

  @Override
  public char symbol() {
    return '-';
  }

  public String toString() {
    return "FreeTile";
  }

}
