package nz.ac.wgtn.swen225.lc.domain;

import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import nz.ac.wgtn.swen225.lc.domain.Tiles.ExitTile;
import nz.ac.wgtn.swen225.lc.domain.Tiles.FreeTile;
import nz.ac.wgtn.swen225.lc.domain.Tiles.KeyTile;
import nz.ac.wgtn.swen225.lc.domain.Tiles.Tile;
import nz.ac.wgtn.swen225.lc.domain.Tiles.TreasureTile;
import nz.ac.wgtn.swen225.lc.domain.Tiles.WallTile;

public class MazeTest {

  @Test
  void mazeConstructorTest() {
    Maze goodMaze = new Maze(5, 5, 3);
    Assertions.assertEquals(goodMaze.getRows(), 5);
    Assertions.assertEquals(goodMaze.getCols(), 5);
    Assertions.assertEquals(goodMaze.initialNumberOfChips(), 3);
    System.out.println(goodMaze);
  }

  @Test
  void mazeGridView() {
    Maze goodMaze = new Maze(5, 5, 3);
    // Assertions.assertNotNull(goodMaze.getTiles());
    Assertions.assertEquals(5, goodMaze.getTiles().length);
    Assertions.assertEquals(5, goodMaze.getTiles()[0].length);
  }

  @Test
  void invalidParams() {
    IllegalArgumentException ex1 = assertThrows(IllegalArgumentException.class, () -> new Maze(-1, 5, 10));
    Assertions.assertEquals("Invalid parameters!", ex1.getMessage());
    IllegalArgumentException ex2 = assertThrows(IllegalArgumentException.class, () -> new Maze(5, -1, 10));
    Assertions.assertEquals("Invalid parameters!", ex2.getMessage());
    IllegalArgumentException ex3 = assertThrows(IllegalArgumentException.class, () -> new Maze(5, 5, -2));
    Assertions.assertEquals("Invalid parameters!", ex3.getMessage());
  }

  @Test
  void getTileTest() {
    Tile[][] layout = { { new WallTile(), new TreasureTile(), new FreeTile() },
        { new WallTile(), new FreeTile(), new ExitTile() },
        { new FreeTile(), new KeyTile(new Key(Colour.red)), new FreeTile() } };
    // Creates empty maze, with no tiles
    Maze m = new Maze(20, 20, 5);
    /*
     * Useful for maze with tile objects in 2d array, but when 2d array is
     * unintialised there is no
     */
    System.out.println(m.getTile(15, 6));
    Maze m2 = new Maze(layout, 1);
    System.out.println(m2.getTile(0, 0));
  }

  @Test
  void setTileTest() {
    Tile[][] layout = { { new WallTile(), new TreasureTile(), new FreeTile() },
        { new WallTile(), new FreeTile(), new ExitTile() },
        { new FreeTile(), new KeyTile(new Key(Colour.red)), new FreeTile() } };
    Maze m = new Maze(layout, 1);
    m.setTile(0, 0, new FreeTile());
    Assertions.assertEquals("FreeTile", m.getTile(0, 0).toString());
  }

  @Test
  void getTileTestInvalid() {
    Maze m = new Maze(20, 20, 5);
    Assertions.assertThrows(IllegalArgumentException.class, () -> m.getTile(-1, 5));
    Assertions.assertThrows(IllegalArgumentException.class, () -> m.getTile(13, -1));
    Assertions.assertThrows(IllegalArgumentException.class, () -> m.getTile(21, 13));
    Assertions.assertThrows(IllegalArgumentException.class, () -> m.getTile(10, 27));
  }

  @Test
  void countChipsTest() {
    Tile[][] layout = { { new WallTile(), new TreasureTile(), new FreeTile() },
        { new WallTile(), new FreeTile(), new ExitTile() }, { new FreeTile(), new FreeTile(), new FreeTile() } };
    Maze m = new Maze(layout, 1);
    Assertions.assertEquals(m.countCurrentChips(), 1);
    System.out.println(m);
    System.out.println(m.getCollectedChips());
  }

  @Test
  void mazeBoundsNullCheck() {
    Tile[][] nullLayout = new Tile[10][10];
    Tile[][] nullGrid = null;
    Tile[][] colsZero = new Tile[0][10];
    Tile[][] rowsZero = new Tile[10][0];
    Tile[][] nonRectangular = new Tile[9][5];
    Tile[][] nonRectangular2 = new Tile[6][10];
    Assertions.assertThrows(IllegalArgumentException.class, () -> new Maze(nullLayout, 1));
    Assertions.assertThrows(IllegalArgumentException.class, () -> new Maze(nullGrid, 1));
    Assertions.assertThrows(IllegalArgumentException.class, () -> new Maze(colsZero, 1));
    Assertions.assertThrows(IllegalArgumentException.class, () -> new Maze(rowsZero, 1));
    Assertions.assertThrows(IllegalArgumentException.class, () -> new Maze(nonRectangular, 1));
    Assertions.assertThrows(IllegalArgumentException.class, () -> new Maze(nonRectangular2, 1));
  }
}
