package nz.ac.wgtn.swen225.lc.recorder;

import java.util.ArrayList;
import java.util.List;

/**
 * Represents a recording with other important data
 */
public class Recording {
	private List<Action> actions;
	
	public Recording() {
		this.actions = new ArrayList<>();
	}
	
	public void addAction(Action action) {
		actions.add(action);
	}
	
	public List<Action> getActions(){return actions;}
	
	public void setActions(List<Action> actions) {this.actions = new ArrayList<>(actions);}
	
}
