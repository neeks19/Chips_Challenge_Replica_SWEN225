package nz.ac.wgtn.swen225.lc.domain;

import java.util.HashMap;
import java.util.Map;

public class Inventory {
    private final Map<String, Integer> keys = new HashMap<>();
    private int chipCount = 0;

    public void addKey(Key key) {
        keys.merge(key.colour(), 1, Integer::sum);
    }

    public boolean hasKey(String colour) {
        return keys.getOrDefault(colour, 0) > 0;
    }
    
    public void addChip() {chipCount++;}
    
    public int collectedChipCount() {return chipCount;}
    
    public boolean hasAllChips(int required) {
    	return chipCount == required;
    }
    
    public String toString() {return "Inventory[keys="+keys+", chips="+chipCount+"]";}
    
}
