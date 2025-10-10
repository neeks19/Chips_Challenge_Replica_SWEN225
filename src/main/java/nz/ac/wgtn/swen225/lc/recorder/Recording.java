package nz.ac.wgtn.swen225.lc.recorder;

import java.util.ArrayList;
import java.util.List;

/**
 * Represents a recording of player actions in a game.
 * Stores the list of actions performed and the level in which the recording was made.
 * author Nikko Aragona, Student ID: 300665363
 */
public class Recording {
  private List<Action> actions;
  private int level;

  /**
   * Creates a Recording for a specific level.
   *
   * @param level the level number associated with this recording
   */
  public Recording(int level) {
    this.actions = new ArrayList<>();
    this.level = level;
  }

  /**
   * Creates empty Recording if no level is assigned.
   */
  public Recording() {
    this.actions = new ArrayList<>();
  }

  /**
   * Adds an action to the recording.
   *
   * @param action the action to add to the recording
   */
  public void addAction(Action action) {
    actions.add(action);
  }

  /**
   * Returns the level associated with this recording.
   *
   * @return the level number
   */
  public int getLevel() {
    return level;
  }

  /**
   * Sets the level for this recording.
   *
   * @param level the level number to set
   */
  public void setLevel(int level) {
    this.level = level;
  }

  /**
   * Returns the list of actions in this recording.
   *
   * @return a list of action objects
   */
  public List<Action> getActions() {
    return actions;
  }

  /**
   * Sets the actions for this recording, replacing any existing actions.
   *
   * @param actions the list of action objects to set
   */
  public void setActions(List<Action> actions) {
    this.actions = new ArrayList<>(actions);
  }
}
