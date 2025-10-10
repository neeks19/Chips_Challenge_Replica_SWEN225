package nz.ac.wgtn.swen225.lc.domain;

/**
 * Enemy that move up and down in a column.
 * @author geigermate@myvuw.ac.nz Mate Geiger Student ID:300659902
 * 
 */
public class VerticalEnemy extends Actor {

  private Maze maze;
  private boolean movingDown = true;

  /**
   * Creates new enemy that moves up and down in a column.
   *
   * @param x    X position
   * @param y    Y position
   * @param maze Vertical enemy maze
   */
  public VerticalEnemy(int x, int y, Maze maze) {
    super(x, y);
    maze.checkBounds(x, y);
    this.maze = maze;
  }

  @Override
  public void chasePlayer(Chap chap, Maze maze) {
    Direction dir = movingDown ? Direction.down : Direction.up;
    if (!move(dir, maze)) { // reverse direction if blocked
      movingDown = !movingDown;
    }
  }

  @Override
  public String toString() {
    return "VerticalEnemy[" + getX() + "," + getY() + "]";
  }

}
