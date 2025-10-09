package nz.ac.wgtn.swen225.lc.domain.Tiles;

import nz.ac.wgtn.swen225.lc.domain.Actor;
import nz.ac.wgtn.swen225.lc.domain.Maze;

/**
 * A tile that is used to transition player to next level
 */
public class ExitTile extends Tile {

  /**
   * Creates new exit tile, and is walkable by actors
   */
  public ExitTile() {
    super(true);
  }

  @Override
  public void interact(Actor actor, Maze maze, int x, int y) {
    System.out.println("Level Finished!");
  }

  @Override
  public boolean isExit() {
    return true;
  }

  @Override
  public char symbol() {
    return 'X';
  }

  public String toString() {
    return "ExitTile";
  }

}
