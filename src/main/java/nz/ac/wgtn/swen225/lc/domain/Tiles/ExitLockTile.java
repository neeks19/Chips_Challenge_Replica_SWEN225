package nz.ac.wgtn.swen225.lc.domain.Tiles;

import nz.ac.wgtn.swen225.lc.domain.Actor;
import nz.ac.wgtn.swen225.lc.domain.Chap;
import nz.ac.wgtn.swen225.lc.domain.Maze;

/**
 * A tile that unlocks if the player has the specified amount of treasures(chips)
 */
public class ExitLockTile extends Tile {

  /**
   * Creates new exit lock tile, specifying that it is not walkable initially
   */
  public ExitLockTile() {
    super(false);
  }

  @Override
  public boolean isWalkable(Actor actor) {
    if (actor instanceof Chap chap) {
      return chap.getInventory().hasAllChips(chap.getMaze().initialNumberOfChips());
    }
    return false;
  }

  @Override
  public void interact(Actor actor, Maze maze, int x, int y) {
    if (actor instanceof Chap chap) {
      if (chap.getInventory().hasAllChips(chap.getMaze().initialNumberOfChips())) {
        chap.getMaze().setTile(x, y, new FreeTile());
      }
    }
  }

  @Override
  public char symbol() {
    return 'L';
  }

  public String toString() {
    return "ExitLockTile";
  }

}
