package nz.ac.wgtn.swen225.lc.domain;

/**
 * Chap the player controlled actor.
 * @author geigermate@myvuw.ac.nz Mate Geiger Student ID:300659902
 */
public class Chap extends Actor {
  private final Inventory inventory;
  private transient Maze maze;

  /**
   * Creates new Chap(player controlled actor).
   *
   * @param x         X position of Chap in maze
   * @param y         Y position of Chap in maze
   * @param maze      Specific game maze
   * @param inventory Inventory which stores in game items, which include keys and
   *                  treasures(chips)
   */
  public Chap(int x, int y, Maze maze, Inventory inventory) {
    super(x, y);
    maze.checkBounds(x, y);
    this.maze = maze;
    this.inventory = inventory;
  }

  /**
   * Returns Chap(Player) specific game maze.
   *
   * @return Maze The specific game maze the Chap object belongs to
   */
  public Maze getMaze() {
    return maze;
  }

  /**
   * Returns Chap(Player) stored items.
   *
   * @return Inventory Stores keys and treasures(chips)
   */
  public Inventory getInventory() {
    return inventory;
  }

  /**
   * Returns Chap in string format with position.
   */
  public String toString() {
    return "Chap[x=" + getX() + ",y=" + getY() + "," + inventory + "]";
  }

  @Override
  public void chasePlayer(Chap player, Maze maze) {
    // Does nothing as its player
  }
}