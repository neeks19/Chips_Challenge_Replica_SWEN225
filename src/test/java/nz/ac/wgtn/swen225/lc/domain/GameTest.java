package nz.ac.wgtn.swen225.lc.domain;

import java.util.List;

import org.junit.jupiter.api.Test;

import nz.ac.wgtn.swen225.lc.domain.Tiles.ExitTile;
import nz.ac.wgtn.swen225.lc.domain.Tiles.FreeTile;
import nz.ac.wgtn.swen225.lc.domain.Tiles.KeyTile;
import nz.ac.wgtn.swen225.lc.domain.Tiles.Tile;
import nz.ac.wgtn.swen225.lc.domain.Tiles.TreasureTile;
import nz.ac.wgtn.swen225.lc.domain.Tiles.WallTile;

public class GameTest {

  @Test
  void gameToStringTest() {
    Tile[][] layout = { { new WallTile(), new TreasureTile(), new FreeTile() },
        { new WallTile(), new FreeTile(), new ExitTile() },
        { new FreeTile(), new KeyTile(new Key(Colour.red)), new FreeTile() } };
    Maze m = new Maze(layout, 1);
    Inventory i = new Inventory();
    Chap c = new Chap(1, 1, m, i);
    Game g = new Game(m, c, List.of());
    System.out.println(g);
  }
  
  @Test
  void invalidGame() {
    
  }

}
