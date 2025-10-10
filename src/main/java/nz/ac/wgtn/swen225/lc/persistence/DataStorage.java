package nz.ac.wgtn.swen225.lc.persistence;

import java.io.Serializable;
import nz.ac.wgtn.swen225.lc.domain.Chap;
import nz.ac.wgtn.swen225.lc.domain.Game;
import nz.ac.wgtn.swen225.lc.domain.Inventory;
import nz.ac.wgtn.swen225.lc.domain.Maze;

/**
 * DataStorage is responsible for storing all relevant game information, mainly
 * game and the int of the level.
 *
 * @author Matthew Huang 300660875
 */
public class DataStorage implements Serializable {
  /**
   * Auto generated serial version UID.
   */
  private static final long serialVersionUID = 1L;

  // Game information
  private Game game;
  private transient Chap chap;
  private transient Maze maze;
  private transient Inventory inventory;
  private int level;

  /**
   * Sets the game and current level.
   *
   * @param game Current game.
   * @param currentLevel Current level.
   */
  public void setGame(Game game, int currentLevel) {
    this.game = game;
    this.level = currentLevel;
  }

  /**
   * Sets the chap.
   *
   * @param chap Current chap.
   */
  public void setChap(Chap chap) {
    this.chap = chap;
  }

  /**
   * Sets the maze.
   *
   * @param maze Current maze.
   */
  public void setMaze(Maze maze) {
    this.maze = maze;
  }

  /**
   * Sets the inventory.
   *
   * @param inventory Current inventory.
   */
  public void setInventory(Inventory inventory) {
    this.inventory = inventory;
  }

  /**
   * Sets the level.
   *
   * @param level Current level.
   */
  public void setLevel(int level) {
    this.level = level;
  }

  /**
   * Returns the game object currently stored.
   *
   * @return Returns a Game object.
   */
  public Game getGame() {
    return game;
  }

  /**
   * Returns the chap object currently stored.
   *
   * @return Returns a Chap object.
   */
  public Chap getChap() {
    return chap;
  }

  /**
   * Returns the maze object currently stored.
   *
   * @return Returns a maze object.
   */
  public Maze getMaze() {
    return maze;
  }

  /**
   * Returns the inventory object currently stored.
   *
   * @return Returns an inventory object.
   */
  public Inventory getInventory() {
    return inventory;
  }

  /**
   * Returns the level integer currently stored.
   *
   * @return Returns the level integer.
   */
  public int getLevel() {
    return this.level;
  }
}
