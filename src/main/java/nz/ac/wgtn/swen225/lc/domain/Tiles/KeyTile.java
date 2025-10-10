package nz.ac.wgtn.swen225.lc.domain.Tiles;

import nz.ac.wgtn.swen225.lc.domain.Actor;
import nz.ac.wgtn.swen225.lc.domain.Chap;
import nz.ac.wgtn.swen225.lc.domain.Key;
import nz.ac.wgtn.swen225.lc.domain.Maze;
import nz.ac.wgtn.swen225.lc.domain.SoundEventListener;

/**
 * A tile that contains a key
 */
public class KeyTile extends Tile {
  private final Key key;

  /**
   * Creates a new key tile with specified key
   * @param key
   */
  public KeyTile(Key key) {
    super(true);
    this.key = key;
  }

  @Override
  public void interact(Actor actor, Maze maze, int x, int y) {
    if (actor instanceof Chap chap) {
      chap.getInventory().addKey(key);
      SoundEventListener listener = chap.getMaze().getSoundEventListener();
      if (listener != null) {
        listener.playKeyPickup();
      }
      maze.setTile(x, y, new FreeTile());
    }
  }

  @Override
  public char symbol() {
    return 'K';
  }

  /**
   * Gets key from specific key tile
   * @return Key Key entity
   */
  public Key getKey() {
    return key;
  }

  public String toString() {
    return "KeyTile[" + key + "]";
  }

}
