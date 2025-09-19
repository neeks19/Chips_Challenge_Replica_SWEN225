package nz.ac.wgtn.swen225.lc.domain;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import nz.ac.wgtn.swen225.lc.domain.Tiles.ExitTile;
import nz.ac.wgtn.swen225.lc.domain.Tiles.FreeTile;
import nz.ac.wgtn.swen225.lc.domain.Tiles.KeyTile;
import nz.ac.wgtn.swen225.lc.domain.Tiles.Tile;
import nz.ac.wgtn.swen225.lc.domain.Tiles.TreasureTile;
import nz.ac.wgtn.swen225.lc.domain.Tiles.WallTile;

public class ChapTest {

	Tile[][] layout = {
		    { new WallTile(), new TreasureTile(), new FreeTile() },
		    { new WallTile(),  new FreeTile(),   new ExitTile()  },
		    { new FreeTile(), new KeyTile(new Key(Colour.RED)),   new FreeTile()  }
	};
	
	String maze = """
           W--
           W-X
           ---
           """;
	
	@Test 
	void createIllegalChapPosition(){
		Chap c = new Chap(5,5);
		Maze m = new Maze(layout);
		Assertions.assertThrows(IllegalArgumentException.class, ()->new Game(m, c));
	}
	
	@Test
	void createLegalChapPosition() {
		Chap c = new Chap(1,1);
		Maze m = new Maze(layout);
		Assertions.assertEquals(c.getX(), 1);
		Assertions.assertEquals(c.getY(), 1);
	}
	
	@Test
	void moveChap() {
		Chap c = new Chap(0,2);
		Maze m = new Maze(layout);
		System.out.println(m);
		//Attempt to move out of bounds check
		Assertions.assertEquals(false, c.move(Direction.UP, m));
		//Pick up chip
		Assertions.assertEquals(true, c.move(Direction.LEFT, m));
		//Move to free tile
		Assertions.assertEquals(true, c.move(Direction.DOWN, m));
		//Move to treasure tile, which is now free tile
		Assertions.assertEquals(true, c.move(Direction.DOWN, m));
		Assertions.assertEquals(true, c.move(Direction.UP, m));
		
		Assertions.assertEquals("Chap[x=1,y=1,Inventory[keys={RED=1}, chips=1]]", c.toString());
		Assertions.assertEquals(maze, m.toString());
	}
}
