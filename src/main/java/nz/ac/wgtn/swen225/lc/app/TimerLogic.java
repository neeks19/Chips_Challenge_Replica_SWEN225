package nz.ac.wgtn.swen225.lc.app;

import javax.swing.JDialog;
import javax.swing.JOptionPane;
import javax.swing.Timer;
import nz.ac.wgtn.swen225.lc.domain.Actor;
import nz.ac.wgtn.swen225.lc.domain.Chap;
import nz.ac.wgtn.swen225.lc.domain.Game;
import nz.ac.wgtn.swen225.lc.domain.Tiles.*;

/**
 * for creating the timer which displays how much time is left
 * and is needed so that the recorder knows what tick the movement was played.
 * 
 * @author Tomuri Keane, Student ID: 300662230
 */
public class TimerLogic {
  private static final Object InfoFieldTile = null;
  private Timer gameTimer;
  private int tick = 0;
  private int currentTime = 0;
  private int timerSpeed = 125;
  private GameScreen screen;
  private LevelHandler level;
  private Game game;
  private boolean hasInfo = false;
  private Chap chap;
  /**
   * TimeLogic constructor.
   *
   * @param screen is the GameScreen for the level
   */
  
  public TimerLogic(GameScreen screen) {
    hasInfo = false;
    this.screen = screen;
    game = screen.getGame();
    level = screen.getLevel();
    // updates the game every tick (125ms)
    this.gameTimer = new Timer(timerSpeed, e -> update());
    chap = screen.getGame().getChap();
  }

  /**
   * start the ticks.
   */
  public void startTimer() {
    gameTimer.start();
  }

  /*
   * plays the recording if its a recorded level updates the screen visuals at the
   * start of each tick allow the player to move
   */
  private void update() {
    System.out.println(level.getLevel());
    // recorded level stuff
    if (screen.getIsRecordedLevel() && screen.getRecordingToPlay() != null) {
      updateRecording();
    }

    // get the tile under chap
    int x = screen.getGame().getChap().getX();
    int y = screen.getGame().getChap().getY();
    var tile = screen.getGame().getGameMaze().getTile(x, y);

    if (tile instanceof InfoFieldTile infoTile) { // safe cast
      if (!hasInfo) {
        popup(infoTile);
        hasInfo = true;
      }
    } else {
      hasInfo = false;
    }

    if (screen.getController().getTime()) {
      runTimer();
    }
  }
  
  /**
   * print what the info tile holds.
   *
   * @param tile level instructions
   */
  public void popup(InfoFieldTile tile) {
    JOptionPane pane = new JOptionPane(tile.getInfo());
    JDialog dialog = pane.createDialog((java.awt.Component) null, "");
    dialog.setVisible(true);
  }

  /**
   *
   * play the recording, if its finished add a popup then return to menu.
   */
  public void updateRecording() {
    screen.getRp().update();
    System.out.println(getTick());
    if (screen.getRecordingToPlay().getActions().getLast().getTick() < getTick()) {
      JOptionPane.showMessageDialog(screen, "Recording finished\nPress to return");
      new MenuScreen();
      screen.dispose();
      gameTimer.stop();
    }
  }

  /**
   *
   * update this every tick to update the game states.
   */
  public void runTimer() {

    screen.getInventoryDisplay().updateInventory(screen.getInventory(), screen.getGame());

    tick++;
    screen.getMazeView().updateGame(screen.getGame());
    screen.getMazeView().repaint();
    screen.getController().setMoved(false);

    // on the second and sixth tick move enemies
    if (tick == 2 || tick == 6) {
      updateEnemies();
    }
    // after 1 second worth of ticks reset tick to 0 and call updateTime()
    if (tick >= (1000 / timerSpeed)) {
      updateTime();
      tick = 0;
    }
  }

  /**
   *
   * currentTime is how many seconds have passed update screen visuals if game has
   * been going for a minute then run onDeath popup with reason if the level is
   * completed and its the final level then show victory screen otherwise go to
   * the next level.
   */
  public void updateTime() {
    currentTime++;
    screen.getTimerLabel()
        .setText("Level: " + level.getLevel() + " " + "Time: " + (60 - currentTime) + "s");

    if (currentTime >= 60) {
      gameTimer.stop();
      resetTimer();
      onDeath("Your time ran out");
    }

    if (level.game().isLevelComplete() && level.getLevel() == 2) {
      VictoryScreen s = new VictoryScreen(game, screen.getRecorder(), screen);
      gameTimer.stop();
      screen.dispose();
      level.stopAmbient();
    } else if (level.game().isLevelComplete()) {
      level.getSound().playWin();
      level.stopAmbient();
      level.setLevel(level.getLevel() + 1);
      screen.newGame(level.changeLevel(level.getLevel()));
      gameTimer.restart();

      currentTime = 0;
    }
  }

  /*
   * make the enemy chase the player, if the enemy location == player location
   * then make the onDeath popup window show up
   */
  private void updateEnemies() {
    for (Actor enemy : screen.getGame().getEnemies()) {
      enemy.chasePlayer(screen.getGame().getChap(), screen.getGame().getGameMaze());
      if (game.checkCollision(enemy, screen.getGame().getChap())) {
        level.getSound().playStung();
        int level = screen.getLevel().getLevel();
        screen.getRecorder().clearCurrent(level);
        onDeath("You Died");
      }
    }
  }

  /**
   * create a popup showing that player lost on yes then the level restarts on no
   * then it disposes the current level and returns to menu.
   *
   * @param reason message on how the player lost
   */
  private void onDeath(String reason) {
    int choice = JOptionPane.showConfirmDialog(null, "Restart Level?", reason,
        JOptionPane.YES_NO_OPTION, JOptionPane.QUESTION_MESSAGE);
    if (choice == JOptionPane.NO_OPTION) {
      level.stopAmbient();
      new MenuScreen();
      screen.dispose();
      gameTimer.stop();
      currentTime = 0;
    }
    if (choice == JOptionPane.YES_OPTION) {
      gameTimer.restart();
      currentTime = 0;
      screen.newGame(level.changeLevel(level.getLevel()));
    }
  }

  // timer getters and setters
  public void setTimer(Timer t) {
    this.gameTimer = t;
  }

  public int getCurrent() {
    return currentTime;
  }

  public void setCurrent(int num) {
    currentTime = num;
  }

  public int getTimer() {
    return timerSpeed;
  }

  public Timer getGameTimer() {
    return gameTimer;
  }
  
  /**
   * reset the ticks (10 ticks per second)
   * update the current time (second).
   */
  public void updateTimer() {
    tick = 0;
    currentTime++;
  }

  /**
   * reset the whole time.
   */
  public void resetTimer() {
    currentTime = 0;
    tick = 0;
  }

  /**
   * return the current tick,
   * if its on level 2, add 6000 to the tick so that they dont get played on level 1.
   *
   * @return tick current game tick
   */
  public int getTick() {
    return (screen.getLevel().getLevel() * 6000 + (currentTime * 10) + tick) - 6000;

  }

  /**
   * for recorder use.
   */
  public void incrementTick() {
    tick++;
    if (tick >= (5000 / timerSpeed)) {
      updateTime();
      tick = 0;
    }
  }
  
  public void setTick(int tick) {
    this.tick = tick;
  }
}
