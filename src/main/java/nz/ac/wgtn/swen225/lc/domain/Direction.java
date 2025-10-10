package nz.ac.wgtn.swen225.lc.domain;

/**
 * Handles the actor direction used for player and enemy movement.
 * @author geigermate@myvuw.ac.nz Mate Geiger Student ID:300659902
 */
public enum Direction {
  /**
   * Up by one tile.
   */
  up(0, -1),
  
  /**
   * Down by one tile.
   */
  down(0, 1),
  /**
   * Left by one tile.
   */
  left(-1, 0), 
  /**
   * Right by one tile.
   */
  right(1, 0);

  private final int dx;
  private final int dy;

  Direction(int dx, int dy) {
    this.dx = dx;
    this.dy = dy;
  }

  /**
   * Get relative x position.
   * 
   * @return Integer how far left or right on the screen
   */
  public int dx() {
    return dx;
  }

  /**
   * Get relative y position.
   * 
   * @return Integer how far up or down on the screen
   */
  public int dy() {
    return dy;
  }

  /**
   * Return nearest direction to relative x and y positions.
   * 
   * @param dx relative x
   * @param dy relative y
   * @return Direction nearest direction(UP, DOWN, LEFT, RIGHT) to given x and y positions
   */
  public static Direction fromDelta(int dx, int dy) {
    for (Direction d : values()) {
      if (d.dx == dx && d.dy == dy)
        return d;
    }
    return null; // invalid delta
  }
}