package nz.ac.wgtn.swen225.lc.renderer;

import nz.ac.wgtn.swen225.lc.domain.Actor;

/**
 * Handles animation state for moving entities in the game.
 */
public class Animate {
    private final int fromX, fromY, toX, toY;
    private final Actor entity;

    public Animate(int fromX, int fromY, int toX, int toY, Actor entity) {
        this.fromX = fromX;
        this.fromY = fromY;
        this.toX = toX;
        this.toY = toY;
        this.entity = entity;
    }

    /**
     * Updates the animation state based on movement direction.
     * (No-op: Add animation logic if you extend Actor with animation methods)
     */
    public void animate() {
        // No animation methods in Actor; add logic here if you extend Actor
        // Example: if (entity instanceof Player) { ... }
    }
}