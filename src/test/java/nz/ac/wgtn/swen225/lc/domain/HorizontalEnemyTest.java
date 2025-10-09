package nz.ac.wgtn.swen225.lc.domain;

import java.util.List;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import nz.ac.wgtn.swen225.lc.domain.Tiles.FreeTile;
import nz.ac.wgtn.swen225.lc.domain.Tiles.Tile;
import nz.ac.wgtn.swen225.lc.domain.Tiles.WallTile;

public class HorizontalEnemyTest {

  Tile[][] layout = {
      { new FreeTile(), new FreeTile(), new WallTile(), new FreeTile(), new FreeTile() },
      { new FreeTile(), new FreeTile(), new FreeTile(), new FreeTile(), new FreeTile() },
      { new FreeTile(), new FreeTile(), new FreeTile(), new FreeTile(), new FreeTile() }
  };

  HorizontalEnemy e = new HorizontalEnemy(1, 1);
  Maze m = new Maze(layout, 2);
  Inventory i = new Inventory();
  Chap c = new Chap(3, 2, m, i);
  Game g = new Game(m, c, List.of(e));
  
  @Test
  void invalidEnemy() {
    var e = new HorizontalEnemy(-1,-1);
    Assertions.assertThrows(IllegalArgumentException.class, ()->new Game(m,c,List.of(e)));
  }
  @Test
  void enemyMove() {
    Assertions.assertEquals(e.getX(), 1);
    Assertions.assertEquals(e.getY(), 1);
    e.chasePlayer(c, m);
    Assertions.assertEquals(e.getX(), 2);
    Assertions.assertEquals(e.getY(), 1);
    e.chasePlayer(c, m);
    Assertions.assertTrue(e.isMovingRight());
    Assertions.assertEquals(e.getX(), 3);
    Assertions.assertEquals(e.getY(), 1);
    e.chasePlayer(c, m);
    System.out.println(e.toString());
    Assertions.assertEquals(e.getX(), 4);
    Assertions.assertEquals(e.getY(), 1);
    e.chasePlayer(c, m);
    System.out.println(e.toString());
    Assertions.assertEquals(e.getX(), 4);
    Assertions.assertEquals(e.getY(), 1);
    e.chasePlayer(c, m);
    Assertions.assertEquals(e.getX(), 3);
    Assertions.assertEquals(e.getY(), 1);
    Assertions.assertFalse(e.isMovingRight());
    System.out.println(e.toString());
  }
  
}
