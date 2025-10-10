package nz.ac.wgtn.swen225.lc.domain;

/**
 * Create new immutable key.
 *
 * @param colour colour of key
 * @author geigermate@myvuw.ac.nz Mate Geiger Student ID:300659902
 */
public record Key(Colour colour) implements Entity {
  private static final String NAME = "Key";

  @Override
  public String getName() {
    return NAME;
  }

  @Override
  public String toString() {
    return "Key[" + colour + "]";
  }
}