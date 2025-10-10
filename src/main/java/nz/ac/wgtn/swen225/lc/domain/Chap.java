package nz.ac.wgtn.swen225.lc.domain;

public class Chap extends Actor {
    private final Inventory inventory;
    private transient Maze maze;


    public Chap(int x, int y, Maze maze, Inventory inventory) {
		super(x, y);
		this.maze = maze;
		this.inventory = inventory;
        this.setFacing(Direction.UP);
    }
    
    public Maze getMaze() {return maze;}
    
    public Inventory getInventory() {return inventory;}
    
    public String toString() {return "Chap[x="+getX()+",y="+getY()+","+inventory+"]";}
}
