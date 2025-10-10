package nz.ac.wgtn.swen225.lc.domain;

public enum Direction {
	up(0,-1), 
	down(0,1), 
	left(-1,0), 
	right(1,0);
	
	private final int dx;
	private final int dy;
	
	Direction(int dx, int dy){
		this.dx = dx;
		this.dy = dy;
	}
	
	public int dx() {return dx;}
	public int dy() {return dy;}
	
	public static Direction fromDelta(int dx, int dy) {
        for (Direction d : values()) {
            if (d.dx == dx && d.dy == dy) return d;
        }
        return null; // invalid delta
    }
}