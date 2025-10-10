package nz.ac.wgtn.swen225.lc.domain;

import java.util.List;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import nz.ac.wgtn.swen225.lc.domain.Tiles.FreeTile;
import nz.ac.wgtn.swen225.lc.domain.Tiles.Tile;
import nz.ac.wgtn.swen225.lc.domain.Tiles.WallTile;

public class VerticalEnemyTest {
  
  Tile[][] layout = {
      { new FreeTile(), new FreeTile(), new WallTile(), new FreeTile(), new FreeTile() },
      { new FreeTile(), new FreeTile(), new FreeTile(), new FreeTile(), new FreeTile() },
      { new FreeTile(), new FreeTile(), new FreeTile(), new FreeTile(), new FreeTile() }
  };

  Maze m = new Maze(layout, 2);
  VerticalEnemy e = new VerticalEnemy(2, 2,m);
  Inventory i = new Inventory();
  Chap c = new Chap(3, 2, m, i);
  Game g = new Game(m, c, List.of(e));
  
  @Test
  void invalidVerticalEnemy() {
    Assertions.assertThrows(IllegalArgumentException.class, ()->new VerticalEnemy(-1,-1,m));
  }
  
  @Test
  void moveVerticalEnemey() {
    System.out.println(e.toString());
    Assertions.assertEquals(e.getX(), 2);
    Assertions.assertEquals(e.getY(), 2);
    e.chasePlayer(c, m);
    System.out.println(e.toString());
    Assertions.assertEquals(e.getX(), 2);
    Assertions.assertEquals(e.getY(), 2);
    e.chasePlayer(c, m);
    System.out.println(e.toString());
    Assertions.assertEquals(e.getX(), 2);
    Assertions.assertEquals(e.getY(), 1);
    e.chasePlayer(c, m);
    Assertions.assertEquals(e.getX(), 2);
    Assertions.assertEquals(e.getY(), 1);
  }
}
