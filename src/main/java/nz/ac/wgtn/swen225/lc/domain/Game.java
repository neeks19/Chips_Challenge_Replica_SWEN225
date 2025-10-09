package nz.ac.wgtn.swen225.lc.domain;

import java.util.List;

/**
 * Handles game creation, which encapsulates the player, enemies and game maze
 */
public class Game {
  private Maze maze;
  private Chap chap;
  private List<Actor> enemies;
  private SoundEventListener soundListener;

  /**
   * Creates default game with predefined maze layout, player position, enemies and enemy positions
   */
  public Game() {
    this.maze = new Maze(9, 9, 10);
    this.chap = new Chap(2, 3, maze, new Inventory());
    this.enemies = List.of(new Enemy(5, 7));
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
    this.maze = maze;
    this.chap = chap;
    this.enemies = enemies;
  }

  /**
   * Used to attach specific sound event listener to game
   * @param listener Sound event listener 
   */
  public void setSoundEventListener(SoundEventListener listener) {
    this.soundListener = listener;
  }

  /**
   * Retrieve sound listener to call specific sounds
   * @return SoundEventListener Sound listener
   */
  public SoundEventListener getSoundListener() {
    return soundListener;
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
   * Return game maze layout
   * @return Maze 2d array of game maze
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

  public String toString() {
    return "Game[\n" + maze + "," + chap + "]";
  }
}
