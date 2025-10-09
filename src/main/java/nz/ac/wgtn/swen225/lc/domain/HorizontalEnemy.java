package nz.ac.wgtn.swen225.lc.domain;

/**
 * Enemy that moves left to right in a row
 */
public class HorizontalEnemy extends Actor {

  private boolean movingRight = true;

  /**
   * Creates new enemy that moves left to right in a row
   * @param x X position
   * @param y Y position
   */
  public HorizontalEnemy(int x, int y) {
    super(x, y);
  }

  @Override
  public void chasePlayer(Chap chap, Maze maze) {
    Direction dir = movingRight ? Direction.RIGHT : Direction.LEFT;
    if (!move(dir, maze)) { // reverse direction if blocked
      movingRight = !movingRight;
    }
  }
  
  public boolean isMovingRight() {
    return movingRight;
  }
}
