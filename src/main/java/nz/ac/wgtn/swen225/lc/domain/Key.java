package nz.ac.wgtn.swen225.lc.domain;

/**
 * Key entity used for unlocking doors in game
 */
public class Key extends Entity {
  private Colour colour;

  /**
   * Create new key with specified colour
   * @param colour Specific colour, Colour.red, green, blue, yellow
   */
  public Key(Colour colour) {
    super("Key");
    this.colour = colour;
  }

  /**
   * Get colour of key
   * @return Colour key colour
   */
  public Colour getColour() {
    return colour;
  }

  public String toString() {
    return "Key[" + colour + "]";
  }
}
