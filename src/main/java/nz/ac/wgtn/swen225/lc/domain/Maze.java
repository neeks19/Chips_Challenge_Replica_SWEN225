package nz.ac.wgtn.swen225.lc.domain;

import java.util.Arrays;
import java.util.Objects;
import java.util.Random;

import nz.ac.wgtn.swen225.lc.domain.Tiles.FreeTile;
import nz.ac.wgtn.swen225.lc.domain.Tiles.Tile;
import nz.ac.wgtn.swen225.lc.domain.Tiles.TreasureTile;
import nz.ac.wgtn.swen225.lc.domain.Tiles.WallTile;

/**
 * Sets up the physical layout of game.
 *  @author geigermate@myvuw.ac.nz Mate Geiger Student ID:300659902
 */
public class Maze {
  private final Tile[][] grid;
  private final int initialNumberOfChips;
  private SoundEventListener soundEventListener;

  /**
   * Generates generic maze with specified number of rows, cols and starting treasure(chip) amount.
   *
   * @param cols Number of columns
   * @param rows Number of rows
   * @param initialNumberOfChips Starting treasure(chip) amount
   * @throws IllegalArgumentException if rows, cols are less than or equal to 0,
   *      or initialNumberOfChips is less than 0 
   */
  public Maze(int cols, int rows, int initialNumberOfChips) {
    checkMazeBounds(cols, rows, initialNumberOfChips);
    this.grid = new Tile[rows][cols];
    for (int r = 0; r < rows; r++) {
      for (int c = 0; c < cols; c++) {
        if (r == 0 || r == rows - 1 || c == 0 || c == cols - 1) {
          grid[r][c] = new WallTile(); // border tiles
        } else {
          grid[r][c] = new FreeTile(); // inside tiles
        }
      }
    }
    this.initialNumberOfChips = initialNumberOfChips;

    int availableTiles = (rows - 2) * (cols - 2) - 1;
    if (initialNumberOfChips > availableTiles) {
      throw new IllegalArgumentException("Not enough space in maze to place all treasure tiles!");
    }

    Random rand = new Random();
    int placed = 0;
    while (placed < initialNumberOfChips) {
      int r = rand.nextInt(rows - 2) + 1;
      int c = rand.nextInt(cols - 2) + 1;

      // Only place treasure on FreeTile
      if (grid[r][c] instanceof FreeTile && !(r == 2 && c == 3)) {
        grid[r][c] = new TreasureTile();
        placed++;
      }
    }
  }

  /**
   * Constructor for custom grid array.
   *
   * @param grid 2d array of tiles
   * @param initialNumberOfChips starting treasure(chip) amount
   */
  public Maze(Tile[][] grid, int initialNumberOfChips) {
    checkMazeBounds(grid);
    // Shallow copy of grid
    this.grid = Arrays.stream(grid).map(Tile[]::clone).toArray(Tile[][]::new);

    // Count TreasureTiles using streams
    this.initialNumberOfChips = initialNumberOfChips;
  }

  /**
   * Attach sound listener to maze.
   *
   * @param listener Sound listener for different tile interactions
   */
  public void setSoundEventListener(SoundEventListener listener) {
    this.soundEventListener = listener;
  }

  /**
   * Retrieve sound listener to maze, to run certain sounds specific to the maze.
   *
   * @return SoundEventListener Sound listener
   */
  public SoundEventListener getSoundEventListener() {
    return soundEventListener;
  }

  /**
   * Retrieve the shallow copy of 2d grid array of maze.
   *
   * @return Tile[][] 2d array of tiles
   */
  public Tile[][] getTiles() {
    return Arrays.stream(grid).map(Tile[]::clone).toArray(Tile[][]::new);
  }

  /**
   * Retrieve specific tile from maze.
   *
   * @param col Specific column(x position)
   * @param row Specific row(y position)
   * @return Tile Tile object
   * @throws IllegalArgumentException if col, row, are less than 0,
   *      or greater than the confines of the specific maze
   */
  public Tile getTile(int col, int row) {
    checkBounds(col, row);
    return grid[row][col];
  }

  /**
   * Set specific tile in maze.
   *
   * @param col Specific column
   * @param row Specific 
   * @param tile the type of tile to be set at specific location in 2d grid array
   * @throws IllegalArgumentException if col, row, are less than 0, 
   *      or greater than the confines of the specific maze
   */
  public void setTile(int col, int row, Tile tile) {
    checkBounds(col, row);
    grid[row][col] = tile;
  }

  /**
   * Get number of columns in maze 2d array.
   *
   * @return Integer Number of columns
   */
  public int getCols() {
    return grid[0].length;
  }

  /**
   * Get number of rows in maze 2d array.
   *
   * @return Integer Number of rows
   */
  public int getRows() {
    return grid.length;
  }

  /**
   * Starting amount of treasures(chips) in maze.
   *
   * @return Integer Number of treasures(chips)
   */
  public int initialNumberOfChips() {
    return initialNumberOfChips;
  }

  /**
   * Counts amount of chips on board at the time.
   *
   * @return Integer number of chips on board
   */
  public int countCurrentChips() {
    return (int) Arrays.stream(grid).flatMap(Arrays::stream)
        .filter(t -> t instanceof TreasureTile).count();
  }

  /**
   * Maze string view.
   */
  public String toString() {
    StringBuilder sb = new StringBuilder();
    for (Tile[] row : grid) {
      for (Tile t : row) {
        sb.append(t == null ? '.' : t.symbol());
      }
      sb.append("\n");
    }
    return sb.toString();
  }

  /**
   * Calculate the number of collected treasures(chips).
   *
   * @return Integer Number of treasures(chips) picked up
   */
  public int getCollectedChips() {
    return initialNumberOfChips - countCurrentChips();
  }

  /**
   * Check for invoking illegal tile position in maze or 
   * actor attempting to move outside of maze bounds.
   *
   * @param col Specified column
   * @param row Specified row
   * @throws IllegalArgumentException if col, row, are less than 0, 
   *      or greater than the confines of the specific maze
   */
  public void checkBounds(int col, int row) {
    if (col < 0 || col >= getCols() || row < 0 || row >= getRows()) {
      throw new IllegalArgumentException("Invalid position: (" + col + "," + row + ")");
    }
  }

  private void checkMazeBounds(int cols, int rows, int numberOfChips) {
    if (cols <= 0 || rows <= 0 || numberOfChips < 0) {
      throw new IllegalArgumentException("Invalid parameters!");
    }
  }

  private void checkMazeBounds(Tile[][] grid) {
    if (grid == null || grid.length == 0 || grid[0].length == 0
        || !Arrays.stream(grid).allMatch(r -> r.length == grid[0].length)) {
      throw new IllegalArgumentException("Invalid grid dimensions!");
    }

    boolean hasNull = Arrays.stream(grid).flatMap(Arrays::stream).anyMatch(Objects::isNull);

    if (hasNull) {
      throw new IllegalArgumentException("Grid contains uninitialised (null) tiles!");
    }
  }
}