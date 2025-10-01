package nz.ac.wgtn.swen225.lc.domain;

import java.util.HashMap;
import java.util.Map;

public class Inventory {
    private final Map<Colour, Integer> keys = new HashMap<>();
    private int chipCount = 0;

    public void addKey(Key key) {
        keys.merge(key.getColour(), 1, Integer::sum);
    }
    
    public void removeKey(Colour colour) {
    	keys.computeIfPresent(colour, (c, count) -> (count > 1) ? count - 1 : null);
    }

    public boolean hasKey(Colour colour) {
        return keys.getOrDefault(colour, 0) > 0;
    }
    
    public void addChip() {chipCount++;}
    
    public int collectedChipCount() {return chipCount;}
    
    public boolean hasAllChips(int required) {
    	return chipCount == required;
    }
    
    public Map<Colour,Integer> getKeys() {
    	return keys;
    }
    
    public String toString() {return "Inventory[keys="+keys+", chips="+chipCount+"]";}
    
}
