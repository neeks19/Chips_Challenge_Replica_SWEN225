package nz.ac.wgtn.swen225.lc.recorder;

import java.util.ArrayList;
import java.util.List;

/**
 * Represents a recording with other important data
 */
public class Recording {
	private String gameId;
	private int level;
	private List<Action> actions;
	
	public Recording() {
		this.actions = new ArrayList<>();
	}
	
	public Recording(String gameId, int level) {
		this();
		this.level = level;
		this.gameId = gameId;
	}
	
	public void addAction(Action action) {
		actions.add(action);
	}
	
	public int getLevel() {return level;}
	public String getGameId() {return gameId;}
	public List<Action> getActions(){return actions;}
	
	public void setGameId(String gameId) {this.gameId = gameId;}
	public void setLevel(int level) {this.level = level;}
	public void setActions(List<Action> actions) {this.actions = new ArrayList<>(actions);}
	
}
