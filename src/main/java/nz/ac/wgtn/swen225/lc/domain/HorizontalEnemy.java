package nz.ac.wgtn.swen225.lc.domain;

/**
 * Enemy that moves left to right in a row.
 * @author geigermate@myvuw.ac.nz Mate Geiger Student ID:300659902
 */
public class HorizontalEnemy extends Actor {

  private boolean movingRight = true;

  /**
   * Creates new enemy that moves left to right in a row.
   *
   * @param x X position
   * @param y Y position
   */
  public HorizontalEnemy(int x, int y) {
    super(x, y);
  }

  @Override
  public void chasePlayer(Chap chap, Maze maze) {
    Direction dir = movingRight ? Direction.right : Direction.left;
    if (!move(dir, maze)) { // reverse direction if blocked
      movingRight = !movingRight;
    }
  }
  
  /**
   * Check enemy is moving right.
   *
   * @return boolean true if moving right otherwise false
   */
  public boolean isMovingRight() {
    return movingRight;
  }

  @Override
  public String toString() {return "HorizontalEnemy["+getX()+","+getY()+"]";}
}
