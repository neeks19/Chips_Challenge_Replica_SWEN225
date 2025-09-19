package nz.ac.wgtn.swen225.lc.recorder;
/**
 * Represents an action and stores when it is done
 */
public class Action {
	private final String type;
	private final int tick;
	private final String direction;
	
	public Action(String type, int tick, String direction) {
		this.type = type;
		this.tick = tick;
		this.direction = direction;
	}
	
	public String getType() {return type;}
	public int getTick() {return tick;}
	public String getDirection() {return direction;}
	
	@Override
	public String toString() {
		return String.format("Action{type='%s', tick=%d, direction='%s'}", type, tick, direction);
	}
}
