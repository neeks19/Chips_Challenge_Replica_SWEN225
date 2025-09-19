package nz.ac.wgtn.swen225.lc.renderer;

import nz.ac.wgtn.swen225.lc.domain.Tile;
import nz.ac.wgtn.swen225.lc.domain.PlayerTile;
import nz.ac.wgtn.swen225.lc.domain.EnemyTile;

/**
 * Handles animation state for moving entities in the game.
 */
public class Animate {
    private final int fromX, fromY, toX, toY;
    private final Tile entity;

    public Animate(int fromX, int fromY, int toX, int toY, Tile entity) {
        this.fromX = fromX;
        this.fromY = fromY;
        this.toX = toX;
        this.toY = toY;
        this.entity = entity;
    }

    /**
     * Updates the animation state based on movement direction.
     */
    public void animate() {
        if (entity instanceof PlayerTile player) {
            if (toX == fromX - 1) player.faceLeft();
            else if (toX == fromX + 1) player.faceRight();
            else if (toY == fromY - 1) player.faceUp();
            else if (toY == fromY + 1) player.faceDown();
            else player.idle();
        } else if (entity instanceof EnemyTile enemy) {
            // Add enemy animation logic if needed
        }
    }
}
