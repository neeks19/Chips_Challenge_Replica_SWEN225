package nz.ac.wgtn.swen225.lc.recorder;

import java.util.ArrayList;
import java.util.List;

/**
 * Represents a recording with actions and level
 */
public class Recording {
	private List<Action> actions;
	private int level;
	
	/**
	 * constructor for recording 
	 * @param level, stores which level recording is on
	 */
	public Recording(int level) {
		this.actions = new ArrayList<>();
		this.level = level;
	}
	
	public Recording() {
		this.actions = new ArrayList<>();
	}
	
	//adds actions to the recording
	public void addAction(Action action) {
		actions.add(action);
	}
	
	//add setters and getters
	public int getLevel() {return level;}
	public void setLevel(int level) {this.level = level;}
	public List<Action> getActions(){return actions;}
	public void setActions(List<Action> actions) {this.actions = new ArrayList<>(actions);}
}
