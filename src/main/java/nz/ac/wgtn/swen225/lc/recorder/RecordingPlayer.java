package nz.ac.wgtn.swen225.lc.recorder;

import javax.swing.Timer;

import nz.ac.wgtn.swen225.lc.app.Controller;
import nz.ac.wgtn.swen225.lc.app.TimerLogic;
import nz.ac.wgtn.swen225.lc.app.GameScreen;
import nz.ac.wgtn.swen225.lc.app.LevelHandler;

/**
 * Controls playback of recordings of player actions.
 * Provides methods to play, pause, step forward/backward, and adjust playback speed.
 * author Nikko Aragona, Student ID: 300665363
 */
public class RecordingPlayer {
  private boolean isPlaying;
  private int currentIndex;
  private Recording currentRecording;
  private Controller c;
  private GameScreen gs;
  private TimerLogic timerLogic;

  /**
   * Creates a RecordingPlayer for the specified GameScreen.
   *
   * @param gs the GameScreen from which to get the controller and timer logic
   */
  public RecordingPlayer(GameScreen gs) {
    isPlaying = false;
    this.gs = gs;
    this.c = gs.getController();
    this.timerLogic = gs.getTimerLogic();
  }

  /** Constructs a RecordingPlayer with no GameScreen. */
  public RecordingPlayer() {
    isPlaying = false;
  }

  /**
   * Plays the specified recording from the beginning.
   *
   * @param record the recording to play
   */
  public void playRecording(Recording record) {
    isPlaying = true;
    currentRecording = record;
    currentIndex = 0;
  }

  /** Updates playback, executing actions at the correct tick. */
  public void update() {
    if (!isPlaying || currentRecording == null) {
      return;
    }

    if (currentIndex >= currentRecording.getActions().size()) {
      isPlaying = false;
      return;
    }

    int currentGameTick = timerLogic.getTick();
    if (currentIndex < currentRecording.getActions().size()
        && currentRecording.getActions().get(currentIndex).getTick() <= currentGameTick) {
      int action = currentRecording.getActions().get(currentIndex).getType();
      c.playAction(action);
      currentIndex++;
    }
  }

  /** Speeds up playback by reducing the timer delay by half. */
  public void speedUp() {
    Timer timer = timerLogic.getGameTimer();
    int currentDelay = timer.getDelay();
    int newDelay = Math.max(30, currentDelay / 2);
    timer.setDelay(newDelay);
  }

  /** Slows down playback by doubling the timer delay. */
  public void slowDown() {
    Timer timer = timerLogic.getGameTimer();
    int currentDelay = timer.getDelay();
    int newDelay = Math.min(1000, currentDelay * 2);
    timer.setDelay(newDelay);
  }

  /** Plays the next action in the recording. */
  public void stepForward() {
    if (currentRecording == null || currentIndex >= currentRecording.getActions().size()) {
      return;
    }

    gs.getTimer().stop();
    boolean wasPlaying = isPlaying;
    isPlaying = false;

    int nextActionTick = currentRecording.getActions().get(currentIndex).getTick();
    TimerLogic timerLogic = gs.getTimerLogic();
    int currentGameTick = timerLogic.getTick();
    int ticksPerSecond = 1000 / timerLogic.getTimer();
    
    //Simulates all the ticks between the actions
    while (currentGameTick < nextActionTick) {
      int tickInSecond = currentGameTick % ticksPerSecond;

      if (tickInSecond == 2 || tickInSecond == 6) {
        for (var enemy : gs.getGame().getEnemies()) {
          enemy.chasePlayer(gs.getGame().getChap(), gs.getGame().getGameMaze());
        }
      }

      timerLogic.incrementTick();
      currentGameTick = timerLogic.getTick();
    }

    int action = currentRecording.getActions().get(currentIndex).getType();
    c.playAction(action);
    currentIndex++;
    
    //Update visuals
    gs.getTimerLabel().setText(
        "Level: " + gs.getLevel().getLevel() + " Time: " + (60 - timerLogic.getCurrent()) + "s");
    gs.getInventoryDisplay().updateInventory(gs.getInventory(), gs.getGame());
    gs.getMazeView().repaint();

    if (wasPlaying) {
      play();
    }
  }

  /** Plays the previous action in the recording. */
  public void stepBackward() {
    if (currentIndex <= 0) {
      return;
    }

    gs.getTimer().stop();
    boolean wasPlaying = isPlaying;
    isPlaying = false;
    
    //Create new game
    LevelHandler levelHandler = gs.getLevel();
    int currentLevel = currentRecording.getLevel();
    
    gs.newGame(levelHandler.changeLevel(currentLevel));
    gs.getMazeView().updateGame(gs.getGame());

    currentIndex--;

    int targetIndex = currentIndex;
    currentIndex = 0;

    int simulatedTick = 0;
    TimerLogic simTimerLogic = gs.getTimerLogic();
    int ticksPerSecond = 1000 / simTimerLogic.getTimer();
    
    //Play all actions until one before current
    for (int i = 0; i < targetIndex; i++) {
      int actionTick = currentRecording.getActions().get(i).getTick();
      int adjustedActionTick = actionTick;

      if (levelHandler.getLevel() == 2 && actionTick >= 6000) {
        adjustedActionTick = actionTick - 6000;
      }
      
      //Moves the enemies
      while (simulatedTick < adjustedActionTick) {
        int tickInSecond = simulatedTick % ticksPerSecond;

        if (tickInSecond == 2 || tickInSecond == 6) {
          for (var enemy : gs.getGame().getEnemies()) {
            enemy.chasePlayer(gs.getGame().getChap(), gs.getGame().getGameMaze());
          }
        }

        simulatedTick++;
      }

      int action = currentRecording.getActions().get(i).getType();
      c.playAction(action);
      currentIndex++;
    }
    
    //Updates timer
    TimerLogic timerLogic = gs.getTimerLogic();
    if (currentIndex > 0) {
      int timeAtStep = currentRecording.getActions().get(currentIndex).getTick();
      int adjustedTick = timeAtStep;

      if (levelHandler.getLevel() == 2 && timeAtStep >= 6000) {
        adjustedTick = timeAtStep - 6000;
      }

      int seconds = adjustedTick / ticksPerSecond;
      int remainderTicks = adjustedTick % ticksPerSecond;

      timerLogic.setCurrent(seconds);
      timerLogic.setTick(remainderTicks);
    } else {
      timerLogic.setCurrent(0);
      timerLogic.resetTimer();
    }
    
    //Update visuals
    gs.getTimerLabel().setText(
        "Level: " + levelHandler.getLevel() + " Time: " + (60 - timerLogic.getCurrent()) + "s");
    gs.getInventoryDisplay().updateInventory(gs.getInventory(), gs.getGame());
    gs.getMazeView().repaint();

    if (wasPlaying) {
      play();
    }
  }

  /** Pauses playback of the recording. */
  public void pause() {
    Timer timer = timerLogic.getGameTimer();
    timer.stop();
    isPlaying = false;
  }

  /** Resumes playback of the recording. */
  public void play() {
    Timer timer = timerLogic.getGameTimer();
    timer.start();
    isPlaying = true;
  }

  /** Returns whether a recording is currently playing. */
  public boolean isPlaying() {
    return isPlaying;
  }
}
