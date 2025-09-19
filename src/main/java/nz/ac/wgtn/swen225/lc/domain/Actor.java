package nz.ac.wgtn.swen225.lc.domain;

public abstract class Actor {
    private int x;
    private int y;

    public Actor(int x, int y) {
        this.x = x;
        this.y = y;
    }

    public int getX() { return x; }
    public int getY() { return y; }

    public void setPos(int x, int y) { this.x = x; this.y =y; }

    public abstract boolean move(Direction dir, Maze m);
}