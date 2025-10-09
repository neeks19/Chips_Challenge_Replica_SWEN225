package nz.ac.wgtn.swen225.lc.domain.Tiles;

import nz.ac.wgtn.swen225.lc.domain.Actor;
import nz.ac.wgtn.swen225.lc.domain.Chap;
import nz.ac.wgtn.swen225.lc.domain.Maze;

/**
 * A tile that gives relevant information to player when its stepped on by player
 */
public class InfoFieldTile extends Tile {

  private final String info;

  /**
   * Creates new tile, with specified information
   * @param info Information or hint for level
   */
  public InfoFieldTile(String info) {
    super(true);
    this.info = info;
  }

  @Override
  public void interact(Actor actor, Maze maze, int x, int y) {
    if (actor instanceof Chap) {
      System.out.println(info);
    }
  }

  @Override
  public char symbol() {
    return '?';
  }

  /**
   * Returns the tile information
   * @return String Tile information
   */
  public String getInfo() {
    return info;
  }

  public String toString() {
    return "InfoTile[" + info + "]";
  }

}
