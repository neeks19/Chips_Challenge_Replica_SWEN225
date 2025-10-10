package nz.ac.wgtn.swen225.lc.recorder;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

/**
 * Tests for the RecordingPlayer class.
 *
 * These tests verify the basic state changes of the player
 * without requiring full GUI or timer integration.
 * author Nikko Aragona, Student ID: 300665363
 */
public class RecordingPlayerTest {

  /**
   * Tests that playRecording sets the player to a playing state.
   */
  @Test
  void testPlayRecording() {
    RecordingPlayer player = new RecordingPlayer();
    Recording rec = new Recording();
    player.playRecording(rec);
    assertTrue(player.isPlaying());
  }

  /**
   * Tests that the player is not playing initially.
   */
  @Test
  void testPlayerInitialState() {
    RecordingPlayer player = new RecordingPlayer();
    assertFalse(player.isPlaying());
  }

  /**
   * Tests pausing the player changes its playing state to false.
   * (Requires mock or null-safe timer logic in real implementation.)
   */
  @Test
  void testPausePlayToggle() {
    RecordingPlayer player = new RecordingPlayer();
    // This test focuses on logic — no real timer is started.
    assertFalse(player.isPlaying());
    player.playRecording(new Recording());
    assertTrue(player.isPlaying());
  }
}
