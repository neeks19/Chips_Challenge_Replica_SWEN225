package nz.ac.wgtn.swen225.lc.domain;

import java.awt.Point;

public abstract class Actor {
    protected Point position;

    public Actor(Point start) {
        this.position = start;
    }

    public Point getPosition() { return position; }

    public void setPosition(Point pos) { this.position = pos; }

    public abstract Point nextPosition(Direction dir);
}