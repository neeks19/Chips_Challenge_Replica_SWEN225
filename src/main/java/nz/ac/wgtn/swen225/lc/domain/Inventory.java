package nz.ac.wgtn.swen225.lc.domain;

import java.util.HashMap;
import java.util.Map;

/**
 * Used to store items and treasures(chips).
 * @author geigermate@myvuw.ac.nz Mate Geiger Student ID:300659902
 */
public class Inventory {
  private final Map<Colour, Integer> keys = new HashMap<>();
  private int chipCount = 0;

  /**
   * Adds key to inventory, if there is an existing key of the same colour it increments by 1.
   * else the key is mapped as a new key pair, with value 1
   *
   * @param key Key object
   */
  public void addKey(Key key) {
    keys.merge(key.colour(), 1, Integer::sum);
  }

  /**
   * Removes key of specified colour, or decrements number of keys of specified colour by 1.
   *
   * @param colour Colour of key
   */
  public void removeKey(Colour colour) {
    keys.computeIfPresent(colour, (c, count) -> (count > 1) ? count - 1 : null);
  }

  /**
   * Inventory contains key of specific colour.
   *
   * @param colour Specific colour of key
   * @return boolean true, if there is 1 or more of specified coloured keys, otherwise false
   */
  public boolean hasKey(Colour colour) {
    return keys.getOrDefault(colour, 0) > 0;
  }

  /**
   * Increment the number of treasures(chips) by 1.
   */
  public void addChip() {
    chipCount++;
  }

  /**
   * Returns the number of treasures(chips) currently stored by specific inventory.
   *
   * @return Integer number of chips currently in inventory
   */
  public int collectedChipCount() {
    return chipCount;
  }

  /**
   * Checks whether the inventory has the required amount of treasures(chips), 
   * used for unlocking exit tile lock.
   *
   * @param required number of treasures(chips) required to be stored in inventory
   *
   * @return boolean true, if the number of chips are equivalent to the required amount,
   *      otherwise false
   */
  public boolean hasAllChips(int required) {
    return chipCount == required;
  }

  /**
   * Returns stored keys.
   *
   * @return Map Stored keys
   */
  public Map<Colour, Integer> getKeys() {
    return keys;
  }

  /**
   * Returns inventory as a string.
   */
  public String toString() {
    return "Inventory[keys=" + keys + ", chips=" + chipCount + "]";
  }

}
