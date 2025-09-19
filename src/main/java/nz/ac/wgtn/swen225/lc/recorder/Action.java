package nz.ac.wgtn.swen225.lc.recorder;
/**
 * Represents an action and stores when it is done
 */
public class Action {
	private final int type;
	private final int tick;
	
	public Action(int type, int tick) {
		this.type = type;
		this.tick = tick;
	}
	
	public int getType() {return type;}
	public int getTick() {return tick;}
	
	@Override
	public String toString() {
		return String.format("Action{type=%d, tick=%d}", type, tick);
	}
}
