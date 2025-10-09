package nz.ac.wgtn.swen225.lc.recorder;
/**
 * Represents an action and stores when it is done
 */
public class Action {
	private final int type;
	private final int tick;
	
	/**
	 * constructor for actions
	 * @param type, stores key type relating to key pressed
	 * @param tick, stores when key is pressed
	 */
	public Action(int type, int tick) {
		this.type = type;
		this.tick = tick;
	}
	
	//getters for action
	public int getType() {return type;}
	public int getTick() {return tick;}
	
	//to string to store in JSON file
	@Override
	public String toString() {
		return String.format("Action{type=%d, tick=%d}", type, tick);
	}
}
