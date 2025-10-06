package nz.ac.wgtn.swen225.lc.persistence;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import nz.ac.wgtn.swen225.lc.domain.*;
import nz.ac.wgtn.swen225.lc.domain.Tiles.*;

public class PersistenceTest {

	@Test void saveTest1() {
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
		
		Inventory inv = new Inventory();
		Maze maze = new Maze(grid,1);
		Chap chap = new Chap(5,5,maze, inv);
		Game game = new Game(maze, chap);
		
		Save.save(game);
	}
	
	@Test void loadTest1() {
		DataStorage ds = Load.load("src/main/resources/levels/save.json");
		System.out.println(ds.getGame());
	}
}
