package nz.ac.wgtn.swen225.lc.domain;

/**
 * Defines specific sound for tile, game, actor interaction
 * @author geigermate@myvuw.ac.nz Mate Geiger Student ID:300659902
 */
public interface SoundEventListener {
  /**
   * Plays a custom move sound
   */
  void playMove();

  /**
   * Plays a custom pickup sound
   */
  void playPickup();

  /**
   * Plays a custom door opening sound
   */
  void playOpenDoor();

  /**
   * Plays a custom locked door sound
   */
  void playLockedDoor();

  /**
   * Plays a custom key pickup sound
   */
  void playKeyPickup();

  /**
   * Plays when enemy is hit/stung
   */
  void playStung();

  /**
   * Plays when player reaches the end of the game
   */
  void playWin();
  
  void playAmbient();
}
