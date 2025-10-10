package nz.ac.wgtn.swen225.lc.domain;

import java.util.Map;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import nz.ac.wgtn.swen225.lc.domain.Tiles.ExitTile;
import nz.ac.wgtn.swen225.lc.domain.Tiles.FreeTile;
import nz.ac.wgtn.swen225.lc.domain.Tiles.KeyTile;
import nz.ac.wgtn.swen225.lc.domain.Tiles.Tile;
import nz.ac.wgtn.swen225.lc.domain.Tiles.TreasureTile;
import nz.ac.wgtn.swen225.lc.domain.Tiles.WallTile;


public class ChapTest {

  Tile[][] layout = { { new WallTile(), new TreasureTile(), new TreasureTile() },
      { new WallTile(), new FreeTile(), new ExitTile() },
      { new FreeTile(), new KeyTile(new Key(Colour.red)), new FreeTile() } };

  String maze = """
      W--
      W-X
      ---
      """;

  Maze m = new Maze(layout, 2);
  Inventory i = new Inventory();
  
  @Test
  void createIllegalChapPosition() {
    Assertions.assertThrows(IllegalArgumentException.class, () -> new Chap(5, 5, m, i));
    Assertions.assertThrows(IllegalArgumentException.class, () -> new Chap(-1, -1, m, i));
  }

  @Test
  void createLegalChapPosition() {
    Chap c = new Chap(1, 1, m, i);
    Assertions.assertEquals(c.getX(), 1);
    Assertions.assertEquals(c.getY(), 1);
    Assertions.assertEquals(c.getFacing(), Direction.up);
    c.getInventory().addKey(new Key(Colour.red));
    Assertions.assertEquals(c.getInventory().getKeys(), Map.of(Colour.red, 1));
  }
  
  @Test
  void testActorToString() {
    Actor c = new Chap(1,1, m, i);
    Assertions.assertEquals(c.toString(), "Chap[x=1,y=1,Inventory[keys={}, chips=0]]");
  }

  @Test
  void illegalMoveChap() {
    Maze m = new Maze(layout, 2);
    Inventory i = new Inventory();
    Chap c = new Chap(0, 2, m, i);
    Assertions.assertThrows(IllegalStateException.class, () -> c.move(null, m));
  }

  @Test
  void moveChap() {
    Maze m = new Maze(layout, 2);
    Inventory i = new Inventory();
    Chap c = new Chap(0, 2, m, i);
    System.out.println(m);
    System.out.println(c);
    // Attempt to move out of bounds check
    Assertions.assertEquals(false, c.move(Direction.down, m));
    // Hits wall
    Assertions.assertEquals(false, c.move(Direction.up, m));
    // Moves to (1,2) Key Tile, and picks up key
    Assertions.assertEquals(true, c.move(Direction.right, m));
    // Check for player position, and key
    Assertions.assertEquals("Chap[x=1,y=2,Inventory[keys={red=1}, chips=0]]", c.toString());
    // Check that freetile was placed after picked up key
    Assertions.assertEquals("""
        W**
        W-X
        ---
        """, m.toString());
    // Move to freetile at (1,1)
    Assertions.assertEquals(true, c.move(Direction.up, m));
    // Move to treasuretile, player chips incremented by 1
    Assertions.assertEquals(true, c.move(Direction.up, m));
    // Check correct chip count amount
    Assertions.assertEquals("Chap[x=1,y=0,Inventory[keys={red=1}, chips=1]]", c.toString());
    // Check that treasuretile was replaced with freetile
    Assertions.assertEquals("""
        W-*
        W-X
        ---
        """, m.toString());
    Assertions.assertEquals(true, c.move(Direction.down, m));
    // Check tile at (1,0) is freetile
    Assertions.assertEquals(true, c.move(Direction.up, m));
    Assertions.assertEquals("Chap[x=1,y=0,Inventory[keys={red=1}, chips=1]]", c.toString());
    System.out.println(c);
  }
}
