package nz.ac.wgtn.swen225.lc.domain;

/**
 * Superclass used to define in game objects such as keys
 */
public abstract class Entity {
  private final String type;

  Entity(String type) {
    this.type = type;
  }

  /**
   * Returns name of object type
   * @return String object type
   */
  public String type() {
    return type;
  }
}
