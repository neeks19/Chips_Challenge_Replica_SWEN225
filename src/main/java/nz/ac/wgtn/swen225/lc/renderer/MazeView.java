package nz.ac.wgtn.swen225.lc.renderer;

import javax.swing.*;
import java.awt.*;
import java.awt.image.BufferedImage;
import nz.ac.wgtn.swen225.lc.domain.*;

public class MazeView extends JPanel {
 private static final int FOCUS_SIZE = 9; // 9x9 focus region
 private static final int TILE_SIZE = 50; // pixels per tile
 private Maze maze;

 public MazeView(Maze maze) {
  this.maze = maze;
  setPreferredSize(new Dimension(FOCUS_SIZE * TILE_SIZE, FOCUS_SIZE * TILE_SIZE));
 }

 @Override
 protected void paintComponent(Graphics g) {
  super.paintComponent(g);
  g.setColor(new Color(46, 39, 82));
  g.fillRect(0, 0, getWidth(), getHeight());

  if (maze == null) return;

  Point playerPos = maze.getPlayerPosition();
  Tile[][] tiles = maze.getTiles();
  int startRow = playerPos.row() - FOCUS_SIZE / 2;
  int startCol = playerPos.col() - FOCUS_SIZE / 2;

  for (int y = 0; y < FOCUS_SIZE; y++) {
   for (int x = 0; x < FOCUS_SIZE; x++) {
    int tileRow = startRow + y;
    int tileCol = startCol + x;
    BufferedImage img = getTileImage(tiles, tileRow, tileCol);
    g.drawImage(img, x * TILE_SIZE, y * TILE_SIZE, TILE_SIZE, TILE_SIZE, null);
   }
  }
  // Draw player at center
  BufferedImage playerImg = SpriteLoader.getSprite("player");
  g.drawImage(playerImg, (FOCUS_SIZE / 2) * TILE_SIZE, (FOCUS_SIZE / 2) * TILE_SIZE, TILE_SIZE, TILE_SIZE, null);
 }

 private BufferedImage getTileImage(Tile[][] tiles, int row, int col) {
  if (row < 0 || col < 0 || row >= tiles.length || col >= tiles[0].length)
   return SpriteLoader.getSprite("floor");
  Tile t = tiles[row][col];
  switch (t.name()) {
   case "wall": return SpriteLoader.getSprite("wall");
   case "treasure": return SpriteLoader.getSprite("treasure");
   case "exitLock": return SpriteLoader.getSprite("exitLock");
   case "exit": return SpriteLoader.getSprite("exit");
   case "info": return SpriteLoader.getSprite("info");
   case "key":
    // Example: handle key color
    return SpriteLoader.getSprite(t.colour().toLowerCase() + "_key");
   case "door":
    return SpriteLoader.getSprite(t.colour().toLowerCase() + "_door");
   case "empty": return SpriteLoader.getSprite("floor");
   default: return SpriteLoader.getSprite("floor");
  }
 }

 public void updateMaze(Maze maze) {
  this.maze = maze;
  repaint();
 }
}