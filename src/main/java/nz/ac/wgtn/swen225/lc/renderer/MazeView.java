package nz.ac.wgtn.swen225.lc.renderer;

import nz.ac.wgtn.swen225.lc.domain.Tiles.WallTile;
import nz.ac.wgtn.swen225.lc.domain.Tiles.TreasureTile;
import nz.ac.wgtn.swen225.lc.domain.Tiles.ExitLockTile;
import nz.ac.wgtn.swen225.lc.domain.Tiles.ExitTile;
import nz.ac.wgtn.swen225.lc.domain.Tiles.InfoFieldTile;
import nz.ac.wgtn.swen225.lc.domain.Tiles.KeyTile;
import nz.ac.wgtn.swen225.lc.domain.Tiles.LockedDoorTile;
import nz.ac.wgtn.swen225.lc.domain.Tiles.FreeTile;
import javax.swing.*;
import java.awt.*;
import java.awt.image.BufferedImage;
import nz.ac.wgtn.swen225.lc.domain.*;
import nz.ac.wgtn.swen225.lc.domain.Tiles.Tile;

/**
 * MazeView is responsible for rendering the visible portion of the maze,
 * including tiles, the player, and enemies, using the appropriate sprites.
 * The view centers on the player and displays a fixed-size area.
 *
 * @author Ajay Kumar 300661099
 */
public class MazeView extends JPanel {
 /** Number of tiles to display in both width and height (focus area). */
 private static final int FOCUS_SIZE = 11;
 /** Size of each tile in pixels. */
 private static final int TILE_SIZE = 50;
 /** Reference to the current game instance. */
 private Game game;

 /**
  * Constructs a MazeView for the given game.
  *
  * @param game the game instance to render
  */
 public MazeView(Game game) {
  this.game = game;
  setPreferredSize(new Dimension(FOCUS_SIZE * TILE_SIZE, FOCUS_SIZE * TILE_SIZE));
 }

 /**
  * Paints the maze, player, and enemies onto the panel.
  *
  * @param g the Graphics context to use for painting
  */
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

  // Draw visible tiles
  for (int y = 0; y < FOCUS_SIZE; y++) {
   for (int x = 0; x < FOCUS_SIZE; x++) {
    int tileRow = startRow + y;
    int tileCol = startCol + x;
    BufferedImage img = getTileImage(tiles, tileRow, tileCol);
    g.drawImage(img, x * TILE_SIZE, y * TILE_SIZE, TILE_SIZE, TILE_SIZE, null);
   }
  }

  // Draw enemies with facing direction
  if (game.getEnemies() != null) {
   for (Actor enemy : game.getEnemies()) {
    int enemyScreenX = (enemy.getX() - startCol) * TILE_SIZE;
    int enemyScreenY = (enemy.getY() - startRow) * TILE_SIZE;
    if (enemyScreenX >= 0 && enemyScreenX < FOCUS_SIZE * TILE_SIZE &&
            enemyScreenY >= 0 && enemyScreenY < FOCUS_SIZE * TILE_SIZE) {
     String enemySpriteKey;
     Direction facing = enemy.getFacing();
     if (facing == null) {
      enemySpriteKey = "enemy";
     } else {
      enemySpriteKey = switch (facing) {
       case LEFT -> "enemy_left";
       case RIGHT -> "enemy_right";
       case UP -> "enemy_up";
       case DOWN -> "enemy_down";
      };
     }
////     Direction face = enemy.getFacing();
////     String enemySpriteKey = switch (face) {
////      case LEFT -> "enemy_left";
////      case RIGHT -> "enemy_right";
////      case UP -> "enemy_up";
////      case DOWN -> "enemy_down";
////      default -> "enemy";
//     };
     BufferedImage enemyImg = SpriteLoader.getSprite(enemySpriteKey);
     g.drawImage(enemyImg, enemyScreenX, enemyScreenY, TILE_SIZE, TILE_SIZE, null);
    }
   }
  }

  // Draw player at center, facing correct direction
  String spriteKey = switch (player.getFacing()) {
   case LEFT -> "player_left";
   case RIGHT -> "player_right";
   case UP -> "player_up";
   case DOWN -> "player_down";
   default -> "player";
  };
  BufferedImage playerImg = SpriteLoader.getSprite(spriteKey);
  g.drawImage(playerImg, (FOCUS_SIZE / 2) * TILE_SIZE, (FOCUS_SIZE / 2) * TILE_SIZE, TILE_SIZE, TILE_SIZE, null);
 }

 /**
  * Returns the sprite image for the specified tile.
  *
  * @param tiles the 2D array of tiles
  * @param row the row index of the tile
  * @param col the column index of the tile
  * @return the BufferedImage representing the tile
  */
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
   return SpriteLoader.getSprite(keyTile.getKey().getColour() + "_key");
  if (t instanceof LockedDoorTile doorTile)
   return SpriteLoader.getSprite(doorTile.getDoorColour() + "_door");
  if (t instanceof FreeTile)
   return SpriteLoader.getSprite("floor");

  return SpriteLoader.getSprite("floor");
 }

 /**
  * Updates the game reference and repaints the view.
  *
  * @param game the new game instance
  */
 public void updateGame(Game game) {
  this.game = game;
  repaint();
 }
}