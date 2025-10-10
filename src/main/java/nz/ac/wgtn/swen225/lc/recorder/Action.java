package nz.ac.wgtn.swen225.lc.recorder;

/**
 * Represents an action performed by the player during the game.
 * Each action stores both the type of action (key pressed)
 * and the tick (time) at which it occurred.
 * author Nikko Aragona, Student ID: 300665363
 */
public class Action {

  private final int type;
  private final int tick;

  /**
   * Creates a Action with the specified type and tick.
   *
   * @param type the action type, representing the key pressed
   * @param tick the game tick at which this action occurred
   */
  public Action(int type, int tick) {
    this.type = type;
    this.tick = tick;
  }

  /**
   * Returns the action type.
   *
   * @return the type of this action
   */
  public int getType() {
    return type;
  }

  /**
   * Returns the tick value representing when this action occurred.
   *
   * @return the tick of this action
   */
  public int getTick() {
    return tick;
  }

  /**
   * Returns a string representation of this action, used for saving to JSON.
   *
   * @return a formatted string containing the action type and tick
   */
  @Override
  public String toString() {
    return String.format("Action{type=%d, tick=%d}", type, tick);
  }
}
