package nz.ac.wgtn.swen225.lc.renderer;

import nz.ac.wgtn.swen225.lc.domain.Tiles.*;
import nz.ac.wgtn.swen225.lc.domain.*;
import javax.swing.*;
import java.awt.*;
import java.awt.image.BufferedImage;

public class MazeView extends JPanel {
    private static final int FOCUS_SIZE = 9; // number of tiles shown in view
    private static final int TILE_SIZE = 50; // pixels per tile
    private Game game;

    public MazeView(Game game) {
        this.game = game;
        setPreferredSize(new Dimension(FOCUS_SIZE * TILE_SIZE, FOCUS_SIZE * TILE_SIZE));
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        g.setColor(new Color(46, 39, 82));
        g.fillRect(0, 0, getWidth(), getHeight());

        if (game == null) return;

        Chap player = game.getChap();
        Tile[][] tiles = game.getGameMaze().getTiles();

        // Calculate top-left tile in view
        int startRow = Math.max(0, player.getY() - FOCUS_SIZE / 2);
        int startCol = Math.max(0, player.getX() - FOCUS_SIZE / 2);

        // Make sure we don't go past the maze bounds
        int maxRow = Math.min(tiles.length, startRow + FOCUS_SIZE);
        int maxCol = Math.min(tiles[0].length, startCol + FOCUS_SIZE);

        for (int row = startRow; row < maxRow; row++) {
            for (int col = startCol; col < maxCol; col++) {
                BufferedImage img = getTileImage(tiles[row][col]);
                int screenX = (col - startCol) * TILE_SIZE;
                int screenY = (row - startRow) * TILE_SIZE;
                g.drawImage(img, screenX, screenY, TILE_SIZE, TILE_SIZE, null);
            }
        }

        // Draw player at his position relative to top-left tile
        int playerScreenX = (player.getX() - startCol) * TILE_SIZE;
        int playerScreenY = (player.getY() - startRow) * TILE_SIZE;
        BufferedImage playerImg = SpriteLoader.getSprite("player");
        g.drawImage(playerImg, playerScreenX, playerScreenY, TILE_SIZE, TILE_SIZE, null);
    }

    private BufferedImage getTileImage(Tile tile) {
        if (tile instanceof WallTile) return SpriteLoader.getSprite("wall");
        if (tile instanceof TreasureTile) return SpriteLoader.getSprite("treasure");
        if (tile instanceof ExitLockTile) return SpriteLoader.getSprite("exitLock");
        if (tile instanceof ExitTile) return SpriteLoader.getSprite("exit");
        if (tile instanceof InfoFieldTile) return SpriteLoader.getSprite("info");
        if (tile instanceof KeyTile) return SpriteLoader.getSprite("key");
        if (tile instanceof LockedDoorTile) return SpriteLoader.getSprite("door");
        if (tile instanceof FreeTile) return SpriteLoader.getSprite("floor");
        return SpriteLoader.getSprite("floor");
    }

    public void updateGame(Game game) {
        this.game = game;
        repaint();
    }
}
