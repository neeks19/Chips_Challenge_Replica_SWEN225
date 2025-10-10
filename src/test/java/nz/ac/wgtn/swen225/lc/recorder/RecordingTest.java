package nz.ac.wgtn.swen225.lc.recorder;

import static org.junit.jupiter.api.Assertions.*;
import java.util.List;
import org.junit.jupiter.api.Test;

/**
 * Tests the functionality of the Recording class.
 * author Nikko Aragona, Student ID: 300665363
 */
public class RecordingTest {

  /**
   * Tests creating a Recording with a specified level.
   */
  @Test
  void testRecordingWithLevel() {
    Recording recording = new Recording(1);
    assertEquals(1, recording.getLevel());
    assertTrue(recording.getActions().isEmpty());
  }

  /**
   * Tests creating a Recording with no specified level.
   */
  @Test
  void testRecordingWithoutLevel() {
    Recording recording = new Recording();
    assertNotNull(recording.getActions());
    assertTrue(recording.getActions().isEmpty());
  }

  /**
   * Tests adding an Action to a Recording.
   */
  @Test
  void testAddAction() {
    Recording recording = new Recording(1);
    Action action = new Action(37, 10);
    recording.addAction(action);

    assertEquals(1, recording.getActions().size());
    assertSame(action, recording.getActions().get(0));
  }

  /**
   * Tests setters for level and actions list.
   */
  @Test
  void testSet() {
    Recording recording1 = new Recording(1);
    recording1.setLevel(2);
    assertEquals(2, recording1.getLevel());

    Action act2 = new Action(20, 2);
    Action act3 = new Action(52, 1);

    recording1.setActions(List.of(act2, act3));
    assertEquals(2, recording1.getActions().size());
    assertEquals(act2, recording1.getActions().get(0));
  }
}
