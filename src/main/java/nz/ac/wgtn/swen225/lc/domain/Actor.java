package nz.ac.wgtn.swen225.lc.domain;

import nz.ac.wgtn.swen225.lc.domain.Tiles.Tile;


/**
 * Superclass to generate player actor and enemy actor(s).
 */
public abstract class Actor {
  private int x;
  private int y;
  private Direction facing = Direction.UP;

  /**
   * Creates new Actor instance.
   * 
   * @param x x position of actor in maze
   * @param y y position of actor in maze
   */
  public Actor(int x, int y) {
    this.x = x;
    this.y = y;
  }

  /**
   * Get which way actor is facing.
   * 
   * @return Direction Direction.UP, DOWN, LEFT, RIGHT
   */
  public Direction getFacing() {
    return facing;
  }

  /**
   * Set which way actor should face.
   * 
   * @param dir Direction.UP, DOWN, LEFT, RIGHT
   */
  public void setFacing(Direction dir) {
    if (dir != null)
      this.facing = dir;
  }

  /**
   * Method to handle enemy movement logic.
   * 
   * @param player Chap or player controlled actor
   * @param maze Specific game maze
   */
  public void chasePlayer(Chap player, Maze maze) {}

  /**
   * Get X position of actor in maze.
   * 
   * @return Integer X position of actor in maze
   */
  public int getX() {
    return x;
  }

  /**
   * Get Y position of actor in maze.
   * 
   * @return Integer Y position of actor in maze
   */
  public int getY() {
    return y;
  }

  public String toString() {
    return "Actor[x=" + getX() + ",y=" + getY() + "]";
  }

  /**
   * Set actor position in maze.
   * 
   * @param x X position in maze
   * @param y Y position in maze
   */
  public void setPos(int x, int y) {
    this.x = x;
    this.y = y;
  }

  /**
   * Move actor by one step/tile in maze.
   * 
   * @param dir Specific direction(UP, DOWN, LEFT, RIGHT)
   * @param m Specific game maze
   * @return boolean true, if move was successful, 
   *      false, if move was illegal due to maze or tile restrictions
   * @throws IllegalStateException if direction is null
   */
  public boolean move(Direction dir, Maze m) {
    if (dir == null) {
      throw new IllegalStateException("Direction cannot be null");
    }

    setFacing(dir);

    int newX = getX() + dir.dx();
    int newY = getY() + dir.dy();

    if (newX < 0 || newX >= m.getCols() || newY < 0 || newY >= m.getRows())
      return false;

    Tile tile = m.getTile(newX, newY);

    if (!tile.isWalkable(this)) {
      //System.out.printf("Move blocked: %s at (%d,%d)%n", tile.getClass().getSimpleName(), newX, newY);
      return false;
    }
    setPos(newX, newY);
    //System.out.printf("%s moved to (%d,%d)%n", getClass().getSimpleName(), getX(), getY());
    tile.interact(this, m, newX, newY);
    return true;
  }
}