package nz.ac.wgtn.swen225.lc.domain;


import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import nz.ac.wgtn.swen225.lc.domain.Tiles.ExitTile;
import nz.ac.wgtn.swen225.lc.domain.Tiles.FreeTile;
import nz.ac.wgtn.swen225.lc.domain.Tiles.Tile;
import nz.ac.wgtn.swen225.lc.domain.Tiles.TreasureTile;
import nz.ac.wgtn.swen225.lc.domain.Tiles.WallTile;

public class MazeTest {
	
	@Test 
	void mazeConstructorTest(){
		Maze goodMaze = new Maze(5,5, 10);
		Assertions.assertEquals(goodMaze.getRows(), 5);
		Assertions.assertEquals(goodMaze.getCols(), 5);
		Assertions.assertEquals(goodMaze.initialNumberOfChips(), 10);
	}
	
	@Test
	void mazeGridView() {
		Maze goodMaze = new Maze(5,5, 10);
		assertNotNull(goodMaze.getTiles());
        assertEquals(5, goodMaze.getTiles().length);
        assertEquals(5, goodMaze.getTiles()[0].length);
	}
	
	@Test
	void invalidParams() {
		IllegalArgumentException ex1 = assertThrows(IllegalArgumentException.class, ()->new Maze(-1, 5, 10));
		assertEquals("Invalid parameters!", ex1.getMessage());
		IllegalArgumentException ex2 = assertThrows(IllegalArgumentException.class, ()->new Maze(5, -1, 10));
		assertEquals("Invalid parameters!", ex2.getMessage());
		IllegalArgumentException ex3 = assertThrows(IllegalArgumentException.class, ()->new Maze(5, 5, -2));
		assertEquals("Invalid parameters!", ex3.getMessage());
	}
	
	@Test
	void getTileTest() {
		Maze m = new Maze(20, 20 , 5);
		System.out.println(m.toString());
		
	}
	
	@Test
	void getTileTestInvalid() {
		Maze m = new Maze(20, 20 , 5);
		Assertions.assertThrows(IllegalArgumentException.class, ()->m.getTile(-1, 5));
		Assertions.assertThrows(IllegalArgumentException.class, ()->m.getTile(13, -1));
	}
	
	@Test
	void countChipsTest() {
		Tile[][] layout = {
			    { new WallTile(), new TreasureTile(), new FreeTile() },
			    { new WallTile(),  new FreeTile(),   new ExitTile()  },
			    { new FreeTile(), new FreeTile(),   new FreeTile()  }
			};
		Maze m = new Maze(layout);
		Assertions.assertEquals(m.countChips(), 1);
		System.out.println(m);
	}
}
