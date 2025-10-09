package nz.ac.wgtn.swen225.lc.persistence;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.List;
import org.junit.jupiter.api.Test;

import nz.ac.wgtn.swen225.lc.domain.*;
import nz.ac.wgtn.swen225.lc.domain.Tiles.*;

public class PersistenceTest {
	/*
	 * Method that returns a grid for testing purposes
	 */
	private Tile[][] testGrid() {
		Tile[][] grid = new Tile[7][7];

		for (int i = 0; i < grid.length; i++) {
			for (int j = 0; j < grid[0].length; j++) {
				grid[i][j] = new FreeTile();
			}
		}
		grid[0][0] = new TreasureTile();
		grid[1][0] = new ExitLockTile();
		grid[2][0] = new ExitTile();
		grid[3][0] = new InfoFieldTile("test");
		grid[4][0] = new KeyTile(new Key(Colour.red));
		grid[5][0] = new LockedDoorTile(Colour.red);
		grid[6][0] = new WallTile();
		
		return grid;
	}
	
	
	@Test
	void saveTest1() {
		Tile[][] grid = testGrid();
		Inventory inv = new Inventory();
		inv.addKey(new Key(Colour.red));
		Maze maze = new Maze(grid, 1);
		Chap chap = new Chap(5, 5, maze, inv);
		Game game = new Game(maze, chap, List.of());
		Save.save(game, "src/test/resources/saves/save1.json");
	}

	@Test
	void loadTest1() {
		DataStorage ds = Load.load("src/test/resources/saves/save1.json");
		Game game = ds.getGame();
		Chap chap = game.getChap();
		Maze loadedMaze = chap.getMaze();
		Inventory inv = chap.getInventory();
		Tile[][] loadedGrid = loadedMaze.getTiles();
		Tile[][] newGrid = testGrid();

		for (int i = 0; i < loadedGrid.length; i++) {
			for (int j = 0; j < loadedGrid[0].length; j++) {
				assertEquals(loadedGrid[i][j].getClass(), newGrid[i][j].getClass());
			}
		}
		
		Inventory newInv = new Inventory();
		newInv.addKey(new Key(Colour.red));
		Maze newMaze = new Maze(newGrid, 1);
		Chap newChap = new Chap(5, 5, newMaze, newInv);
		
		assertEquals(chap.getX(), newChap.getX());
		assertEquals(chap.getY(), newChap.getY());		
		assertEquals(inv, newChap.getInventory());
	}
	
	@Test
	void badFilepath() {
		Tile[][] grid = testGrid();
		Inventory inv = new Inventory();
		Maze maze = new Maze(grid, 1);
		Chap chap = new Chap(5, 5, maze, inv);
		Game game = new Game(maze, chap, List.of());
		
		assertDoesNotThrow(() -> {
			Save.save(game, "src/test/resources/fakepath/save1.json");
		});
		
		assertDoesNotThrow(() -> {
			Load.load("src/test/resources/fakepath/save1.json");
		});
	}
	
	@Test
	void nullFilepath() {
		Tile[][] grid = testGrid();
		Inventory inv = new Inventory();
		Maze maze = new Maze(grid, 1);
		Chap chap = new Chap(5, 5, maze, inv);
		Game game = new Game(maze, chap, List.of());
		
		assertThrows(NullPointerException.class, () -> {
			Save.save(game, null);
		});
		
		assertThrows(NullPointerException.class, () -> {
			Load.load(null);
		});
	}
}
