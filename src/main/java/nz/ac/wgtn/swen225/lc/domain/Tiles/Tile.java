package nz.ac.wgtn.swen225.lc.domain.Tiles;

import nz.ac.wgtn.swen225.lc.domain.Actor;
import nz.ac.wgtn.swen225.lc.domain.Maze;

/**
 * Superclass for all tiles defined in game
 */
public abstract class Tile {
  private boolean walkable;

  /**
   * Creates a new tile, specifying whether the tile can be moved on top of by an actor
   * @param walkable Actor can move on this tile or cannot
   */
  public Tile(boolean walkable) {
    this.walkable = walkable;
  }

  /**
   * Checks whether actor can or cannot move on this tile
   * @param actor Player or Enemy
   * @return boolean true, if tile is walkable, otherwise false
   */
  public boolean isWalkable(Actor actor) {
    return walkable;
  }

  /**
   * Specific symbol for tile, used for J Unit testing
   * @return char Singular character that represents tile
   */
  public abstract char symbol();

  /**
   * Define player or actor interaction with tile
   * @param actor Player or enemy
   * @param maze Specific game maze
   * @param x Specific x position
   * @param y Specific y position
   */
  public abstract void interact(Actor actor, Maze maze, int x, int y);

  /**
   * Define whether tile is exit tile or not
   * @return boolean true, if tile is exit tile, otherwise false
   */
  public boolean isExit() {
    return false;
  }

}
