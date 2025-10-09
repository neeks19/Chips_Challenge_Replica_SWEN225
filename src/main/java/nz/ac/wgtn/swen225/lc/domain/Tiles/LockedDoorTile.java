package nz.ac.wgtn.swen225.lc.domain.Tiles;

import nz.ac.wgtn.swen225.lc.domain.Actor;
import nz.ac.wgtn.swen225.lc.domain.Chap;
import nz.ac.wgtn.swen225.lc.domain.Colour;
import nz.ac.wgtn.swen225.lc.domain.Maze;
import nz.ac.wgtn.swen225.lc.domain.SoundEventListener;

/**
 * A tile that can be opened using a key
 */
public class LockedDoorTile extends Tile {
  private final Colour colour;

  /**
   * Creates a new locked door with a specific colour, which is used for checking opening logic
   * @param colour Specific colour
   */
  public LockedDoorTile(Colour colour) {
    super(false);
    this.colour = colour;
  }

  @Override
  public boolean isWalkable(Actor actor) {
    if (!(actor instanceof Chap chap)) {
      return false;
    }
    SoundEventListener listener = chap.getMaze().getSoundEventListener();
    if (chap.getInventory().hasKey(colour) && listener != null)
      listener.playOpenDoor();
    if (listener != null)
      listener.playLockedDoor();
    return chap.getInventory().hasKey(colour);
  }

  @Override
  public void interact(Actor actor, Maze maze, int x, int y) {
    if (actor instanceof Chap chap) {
      if (chap.getInventory().hasKey(colour)) {
        chap.getInventory().removeKey(colour);
        maze.setTile(x, y, new FreeTile());
      }

    }
  }

  @Override
  public char symbol() {
    return 'D';
  }

  /**
   * Gets the colour of the door
   * @return Colour Colour of door
   */
  public Colour getDoorColour() {
    return colour;
  }

  public String toString() {
    return "LockedDoorTile[" + colour + "]";
  }
}
