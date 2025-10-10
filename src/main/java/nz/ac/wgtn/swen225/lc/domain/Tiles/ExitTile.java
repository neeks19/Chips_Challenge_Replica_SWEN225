package nz.ac.wgtn.swen225.lc.domain.Tiles;

import nz.ac.wgtn.swen225.lc.domain.Actor;
import nz.ac.wgtn.swen225.lc.domain.Chap;
import nz.ac.wgtn.swen225.lc.domain.Maze;

/**
 * A tile that is used to transition player to next level.
 * @author geigermate@myvuw.ac.nz Mate Geiger
 */
public class ExitTile extends Tile {

  /**
   * Creates new exit tile, and is walkable by actors.
   */
  private boolean isLevelFinished;
  
  /**
   * Create new exitTile.
   */
  public ExitTile() {
    super(true);
    this.isLevelFinished = false;
  }

  @Override
  public void interact(Actor actor, Maze maze, int x, int y) {
    if(actor instanceof Chap chap) {
      isLevelFinished = true;
    }
  }

  /**
   * Check level finished.
   *
   * @return boolean True, level finished, otherwise false
   */
  public boolean isLevelFinished() {
    return isLevelFinished;
  }
  
  @Override
  public boolean isExit() {
    return true;
  }

  @Override
  public char symbol() {
    return 'X';
  }

  /**
   * ToString to return tile.
   */
  public String toString() {
    return "ExitTile";
  }

}
