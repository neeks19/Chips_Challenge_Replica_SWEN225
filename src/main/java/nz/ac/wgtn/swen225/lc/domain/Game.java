package nz.ac.wgtn.swen225.lc.domain;

import java.util.List;

/**
 * Handles game creation, which encapsulates the player, enemies and game maze.
 * @author geigermate@myvuw.ac.nz Mate Geiger Student ID:300659902
 */
public class Game {
  private Maze maze;
  private Chap chap;
  private List<Actor> enemies;
  private SoundEventListener soundEventListener;

  /**
   * Creates default game with predefined maze layout, player position, enemies and enemy positions
   */
  public Game() {
    this.maze = new Maze(9, 9, 10);
    this.chap = new Chap(2, 3, maze, new Inventory());
    this.enemies = List.of(new Enemy(5, 7, maze));
  }

  /**
   * Creates custom game with custom maze, chap(player), and enemies
   * @param maze Game maze layout
   * @param chap Player
   * @param enemies List of enemies in maze
   */
  // Use this constructor
  public Game(Maze maze, Chap chap, List<Actor> enemies) {
    maze.checkBounds(chap.getX(), chap.getY());
    enemies.forEach(e->maze.checkBounds(e.getX(), e.getY()));
    this.maze = maze;
    this.chap = chap;
    this.enemies = enemies;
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
   * Check player has collected all treasure in maze and player is on the exit tile
   * @return boolean true, if both conditions are met, otherwise false
   */
  public boolean isLevelComplete() {
    return collectedAllTreasures() && onExit();
  }

  private boolean onExit() {
    return maze.getTile(chap.getX(), chap.getY()).isExit();
  }

  private boolean collectedAllTreasures() {
    return chap.getInventory().hasAllChips(maze.initialNumberOfChips());
  }

  /**
   * Check for collision between two actors, such as player and enemy
   * @param a1 Actor 
   * @param a2 Actor
   * @return boolean true, if the two actors are in the same x,y positions, otherwise returns false
   */
  public boolean checkCollision(Actor a1, Actor a2) {
    return a1.getX() == a2.getX() && a1.getY() == a2.getY();
  }

  /**
   * Retrieve enemies from specific game
   * @return List<Actor> list of enemies associated with specific game
   */
  public List<Actor> getEnemies() {
    return enemies;
  }

  /**
   * Returns player instance
   * @return Chap specific player instance
   */
  public Chap getChap() {
    return chap;
  }

  /**
   * Set new player instance in game
   * @param chap new player instance
   */
  public void setChap(Chap chap) {
    this.chap = chap;
  }

  /**
   * Return game maze object which stores layout
   * @return Maze Maze object that stores 2d array
   */
  public Maze getGameMaze() {
    return maze;
  }

  /**
   * Set maze for specific game
   * @param maze Custom maze
   */
  public void setGameMaze(Maze maze) {
    this.maze = maze;
  }
  /**
   * 
   */
  public String toString() {
    return "Game[\n" + maze + "," + chap + "]";
  }
}
