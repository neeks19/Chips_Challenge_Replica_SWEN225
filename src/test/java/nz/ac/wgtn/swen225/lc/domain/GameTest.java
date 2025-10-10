package nz.ac.wgtn.swen225.lc.domain;

import java.util.List;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import nz.ac.wgtn.swen225.lc.domain.Tiles.ExitTile;
import nz.ac.wgtn.swen225.lc.domain.Tiles.FreeTile;
import nz.ac.wgtn.swen225.lc.domain.Tiles.KeyTile;
import nz.ac.wgtn.swen225.lc.domain.Tiles.Tile;
import nz.ac.wgtn.swen225.lc.domain.Tiles.TreasureTile;
import nz.ac.wgtn.swen225.lc.domain.Tiles.WallTile;

public class GameTest {

  Tile[][] layout = { { new WallTile(), new TreasureTile(), new FreeTile() },
      { new WallTile(), new FreeTile(), new ExitTile() },
      { new FreeTile(), new KeyTile(new Key(Colour.red)), new FreeTile() } };
  Maze m = new Maze(layout, 2);
  Inventory i = new Inventory();
  Chap c = new Chap(1, 1, m, i);
  Enemy e = new Enemy(1,0,m);
  Game g = new Game(m, c, List.of(e));
  
  @Test
  void gameToStringTest() {
    Assertions.assertEquals(g.toString(), "Game[\n"
        + "W*-\n"
        + "W-X\n"
        + "-K-\n"
        + ",Chap[x=1,y=1,Inventory[keys={}, chips=0]]]");
  }
  
  @Test
  void isLevelCompleteNoChipsOnExit() {
    //On exit but no chips
    c.move(Direction.RIGHT, m);
    Assertions.assertFalse(g.isLevelComplete());
  }
  
  @Test
  void isLevelCompleteWithChipsOnExit() {
    c.getInventory().addChip();
    c.move(Direction.RIGHT, m);
    Assertions.assertFalse(g.isLevelComplete());
    c.getInventory().addChip();
    Assertions.assertTrue(g.isLevelComplete());
  }
  
  @Test
  void isLevelCompleteWithChipsNotOnExit() {
    c.getInventory().addChip();
    c.getInventory().addChip();
    Assertions.assertFalse(g.isLevelComplete());
  }
  
  @Test
  void collisionCheckTrue() {
    e.chasePlayer(c, g.getGameMaze());
    Assertions.assertTrue(g.checkCollision(e, c));
  }
  
  @Test
  void collisionCheckFalse() {
    Assertions.assertFalse(g.checkCollision(e, c));
  }
  
  @Test
  void setGame() {
    Assertions.assertEquals(g.getGameMaze(), m);
    var m2 = new Maze(6,6,1);
    g.setGameMaze(m2);
    Assertions.assertEquals(g.getGameMaze(), m2);
  }
  
  @Test
  void invalidGameParameters() {
    Assertions.assertThrows(IllegalArgumentException.class, 
        ()->new Game(m,c,List.of(new Enemy(-1,-1,m), new Enemy(14,10,m))));
  }
  
  @Test
  void defaultGame() {
    Game g = new Game();
    Assertions.assertEquals(g.getChap().getX(), 2);
    Assertions.assertEquals(g.getChap().getY(), 3);
    var e = g.getEnemies().get(0);
    Assertions.assertEquals(e.getX(), 5);
    Assertions.assertEquals(e.getY(), 7);
  }
  
  @Test
  void setChap() {
    Game g = new Game();
    g.setChap(new Chap(3,3,g.getGameMaze(),i));
    Assertions.assertEquals(g.getChap().getX(), 3);
    Assertions.assertEquals(g.getChap().getY(), 3);
  }

}
