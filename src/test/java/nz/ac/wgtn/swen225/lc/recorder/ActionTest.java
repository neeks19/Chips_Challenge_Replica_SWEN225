package nz.ac.wgtn.swen225.lc.recorder;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;

/**
 * Tests for the Action class.
 * author Nikko Aragona, Student ID: 300665363
 */
public class ActionTest {

  /**
   * Tests creating an Action and verifying its fields.
   */
  @Test
  void testActionMaking() {
    Action action = new Action(37, 10);
    assertEquals(37, action.getType());
    assertEquals(10, action.getTick());
  }

  /**
   * Tests the toString method of Action.
   */
  @Test
  void testActionToString() {
    Action action = new Action(37, 10);
    String result = action.toString();
    assertEquals("Action{type=37, tick=10}", result);
  }
}
