package nz.ac.wgtn.swen225.lc.domain;

/**
 * Key entity used for unlocking doors in game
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