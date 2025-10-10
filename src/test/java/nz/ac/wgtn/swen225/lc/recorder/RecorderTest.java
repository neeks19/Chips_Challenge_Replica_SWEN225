package nz.ac.wgtn.swen225.lc.recorder;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * Tests for the Recorder class.
 * author Nikko Aragona, Student ID: 300665363
 */
public class RecorderTest {

  /** Recorder instance used in tests. */
  private Recorder recorder;

  /**
   * Sets up a new Recorder before each test.
   */
  @BeforeEach
  void setUp() {
    recorder = new Recorder();
  }

  /**
   * Tests that the Recorder constructor initializes fields correctly.
   */
  @Test
  void testRecorderConstructor() {
    assertNotNull(recorder);
    assertNull(recorder.getCurrent());
    assertFalse(recorder.getIsRecording());
  }

  /**
   * Tests starting a new recording with a given level.
   */
  @Test
  void testStartRecording() {
    recorder.startRecording(1);
    assertEquals(1, recorder.getCurrent().getLevel());
    assertTrue(recorder.getIsRecording());
  }

  /**
   * Tests stopping and continuing a recording.
   */
  @Test
  void testContinueAndStopRecording() {
    recorder.startRecording(1);
    recorder.stopRecording();
    assertFalse(recorder.getIsRecording());
    recorder.continueRecording();
    assertTrue(recorder.getIsRecording());
  }

  /**
   * Tests recording actions and clearing the current recording.
   */
  @Test
  void testAddActionAndClear() {
    recorder.startRecording(1);
    recorder.recordAction(12, 12);
    assertEquals(1, recorder.getCurrent().getActions().size());

    recorder.clearCurrent(1);
    assertTrue(recorder.getCurrent().getActions().isEmpty());

    recorder.stopRecording();
    recorder.recordAction(12, 12);
    assertEquals(0, recorder.getCurrent().getActions().size());
  }

  /**
   * Tests setting the current recording manually.
   */
  @Test
  void testSetCurrent() {
    recorder.startRecording(1);
    recorder.recordAction(12, 12);

    Recording recording = new Recording();
    recording.addAction(new Action(1, 2));
    recording.addAction(new Action(2, 1));

    recorder.setCurrent(recording);
    assertEquals(2, recording.getActions().size());
  }
}
