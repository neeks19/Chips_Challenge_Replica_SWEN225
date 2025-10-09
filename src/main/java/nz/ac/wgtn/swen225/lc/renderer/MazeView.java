package nz.ac.wgtn.swen225.lc.renderer;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.image.BufferedImage;

import javax.swing.JPanel;

import nz.ac.wgtn.swen225.lc.domain.Actor;
import nz.ac.wgtn.swen225.lc.domain.Game;
import nz.ac.wgtn.swen225.lc.domain.Tiles.ExitLockTile;
import nz.ac.wgtn.swen225.lc.domain.Tiles.ExitTile;
import nz.ac.wgtn.swen225.lc.domain.Tiles.FreeTile;
import nz.ac.wgtn.swen225.lc.domain.Tiles.InfoFieldTile;
import nz.ac.wgtn.swen225.lc.domain.Tiles.KeyTile;
import nz.ac.wgtn.swen225.lc.domain.Tiles.LockedDoorTile;
import nz.ac.wgtn.swen225.lc.domain.Tiles.Tile;
import nz.ac.wgtn.swen225.lc.domain.Tiles.TreasureTile;
import nz.ac.wgtn.swen225.lc.domain.Tiles.WallTile;

public class MazeView extends JPanel {
 private static final int FOCUS_SIZE = 11;
 private static final int TILE_SIZE = 50;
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

  Actor player = game.getChap();
  Tile[][] tiles = game.getGameMaze().getTiles();
  int startRow = player.getY() - FOCUS_SIZE / 2;
  int startCol = player.getX() - FOCUS_SIZE / 2;

  for (int y = 0; y < FOCUS_SIZE; y++) {
   for (int x = 0; x < FOCUS_SIZE; x++) {
    int tileRow = startRow + y;
    int tileCol = startCol + x;
    BufferedImage img = getTileImage(tiles, tileRow, tileCol);
    g.drawImage(img, x * TILE_SIZE, y * TILE_SIZE, TILE_SIZE, TILE_SIZE, null);
   }
  }

  // Draw enemies
  if (game.getEnemies() != null) {
   for (Actor enemy : game.getEnemies()) {
    int enemyScreenX = (enemy.getX() - startCol) * TILE_SIZE;
    int enemyScreenY = (enemy.getY() - startRow) * TILE_SIZE;
    if (enemyScreenX >= 0 && enemyScreenX < FOCUS_SIZE * TILE_SIZE &&
            enemyScreenY >= 0 && enemyScreenY < FOCUS_SIZE * TILE_SIZE) {
     BufferedImage enemyImg = SpriteLoader.getSprite("enemy");
     g.drawImage(enemyImg, enemyScreenX, enemyScreenY, TILE_SIZE, TILE_SIZE, null);
    }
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

  if (t instanceof WallTile)
   return SpriteLoader.getSprite("wall");
  if (t instanceof TreasureTile)
   return SpriteLoader.getSprite("treasure");
  if (t instanceof ExitLockTile)
   return SpriteLoader.getSprite("exitLock");
  if (t instanceof ExitTile)
   return SpriteLoader.getSprite("exit");
  if (t instanceof InfoFieldTile)
   return SpriteLoader.getSprite("info");
  if (t instanceof KeyTile keyTile)
   return SpriteLoader.getSprite(keyTile.getKey().getColour()+"_key");
  if (t instanceof LockedDoorTile doorTile)
   return SpriteLoader.getSprite(doorTile.getDoorColour()+"_door");
  if (t instanceof FreeTile)
   return SpriteLoader.getSprite("floor");

  return SpriteLoader.getSprite("floor");
 }

 public void updateGame(Game game) {
  this.game = game;
  repaint();
 }
}