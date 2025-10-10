package nz.ac.wgtn.swen225.lc.domain;

import java.util.List;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import nz.ac.wgtn.swen225.lc.domain.Tiles.FreeTile;
import nz.ac.wgtn.swen225.lc.domain.Tiles.Tile;
import nz.ac.wgtn.swen225.lc.domain.Tiles.WallTile;

public class EnemyTest {

  Tile[][] layout = {
      { new FreeTile(), new FreeTile(), new FreeTile(), new FreeTile(), new FreeTile() },
      { new FreeTile(), new FreeTile(), new FreeTile(), new FreeTile(), new FreeTile() },
      { new FreeTile(), new FreeTile(), new FreeTile(), new FreeTile(), new FreeTile() }
  };

  Maze m = new Maze(layout, 2);
  Enemy e = new Enemy(1, 1,m);
  Inventory i = new Inventory();
  Chap c = new Chap(3, 2, m, i);
  Game g = new Game(m, c, List.of(e));
  @Test
  void invalidEnemy() {
    Assertions.assertThrows(IllegalArgumentException.class, ()->new Enemy(-1,-1,m));
  }
  
  @Test
  void enemyMovement() {
    Assertions.assertEquals(e.getX(), 1);
    Assertions.assertEquals(e.getY(), 1);
    e.chasePlayer(c, m);
    Assertions.assertEquals(e.getX(), 2);
    Assertions.assertEquals(e.getY(), 1);
    e.chasePlayer(c, m);
    Assertions.assertEquals(e.getX(), 3);
    Assertions.assertEquals(e.getY(), 1);
    e.chasePlayer(c, m);
    Assertions.assertEquals(e.getX(), 3);
    Assertions.assertEquals(e.getY(), 2);
    Assertions.assertTrue(g.checkCollision(e, c));
  }
  
  @Test
  void noPathFound() {
    Tile[][] layout = {
        { new WallTile(), new WallTile(), new WallTile(), new FreeTile(), new FreeTile() },
        { new WallTile(), new FreeTile(), new WallTile(), new FreeTile(), new FreeTile() },
        { new WallTile(), new WallTile(), new WallTile(), new FreeTile(), new FreeTile() }
    };
    
    Maze m = new Maze(layout, 2);
    Inventory i = new Inventory();
    Chap c = new Chap(3, 2, m, i);
    
    Assertions.assertEquals(e.getX(), 1);
    Assertions.assertEquals(e.getY(), 1);
    e.chasePlayer(c, m);
    System.out.println(e.toString());
    Assertions.assertEquals(e.getX(), 1);
    Assertions.assertEquals(e.getY(), 1);
  }
}
