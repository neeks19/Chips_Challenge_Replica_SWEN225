package nz.ac.wgtn.swen225.lc.recorder;

import java.util.ArrayList;
import java.util.List;

/**
 * Represents a recording with other important data
 */
public class Recording {
	private List<Action> actions;
	private int level;
	
	public Recording(int level) {
		this.actions = new ArrayList<>();
		this.level = level;
	}
	
	public Recording() {
		this.actions = new ArrayList<>();
	}
	
	
	public void addAction(Action action) {
		actions.add(action);
	}
	
	public int getLevel() {return level;}
	
	public void setLevel(int level) {this.level = level;}
	
	public List<Action> getActions(){return actions;}
	
	public void setActions(List<Action> actions) {this.actions = new ArrayList<>(actions);}
	
}
