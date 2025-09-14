package nz.ac.wgtn.swen225.lc.domain;

import java.awt.Point;

public class Chap extends Actor {
    private final Inventory inventory = new Inventory();

    public Chap(Point start) {
        super(start);
    }

    @Override
    public Point nextPosition(Direction dir) {
        return switch (dir) {
            case UP -> new Point(position.x, position.y - 1);
            case DOWN -> new Point(position.x, position.y + 1);
            case LEFT -> new Point(position.x - 1, position.y);
            case RIGHT -> new Point(position.x + 1, position.y);
        };
    }

    public Inventory getInventory() {
        return inventory;
    }
}
