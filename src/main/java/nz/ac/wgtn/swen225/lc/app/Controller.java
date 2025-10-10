package nz.ac.wgtn.swen225.lc.app;

import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import javax.swing.JOptionPane;
import nz.ac.wgtn.swen225.lc.domain.Direction;
import nz.ac.wgtn.swen225.lc.recorder.Recorder;
import nz.ac.wgtn.swen225.lc.renderer.MazeView;
import nz.ac.wgtn.swen225.lc.renderer.SoundManager;

/**
 * play actions or do operations based on what buttons were pressed.
 * save those keys pressed so that recorder is able to replay the game.
 * 
 * @author Tomuri Keane, Student ID: 300662230
 */
public class Controller implements KeyListener { 
  boolean hasMoved = false;
  SoundManager sound = new SoundManager();
  private GameScreen screen;
  private Recorder recorder;
  private MazeView maze;
  private LevelHandler level;
  private TimerLogic timerLogic;
  private boolean isGamePaused = false;
  private boolean isRecordingPlaying = false;
  private boolean time = true;
  int i = 0;

  /**
   * controller creation for when the level is recorded.
   *
   * @param screen          used to send new game states to
   * @param w               used to create visuals for the game
   * @param isRecordedLevel used to stop keys from being pressed during recording. 
   */
  public Controller(GameScreen screen, MazeView w, Boolean isRecordedLevel) {
    this.screen = screen;
    this.maze = w;
    this.recorder = screen.getRecorder();
    System.out.println(isRecordedLevel);
    this.timerLogic = screen.getTimerLogic();
    if (isRecordedLevel) {
      w.repaint();
    }
    this.level = screen.getLevel();
  }
  
  /**
   * controller creation for when the game is being played.
   *
   * @param screen used to send new game states to
   * @param w      used to create visuals for the game
   */
  public Controller(GameScreen screen, MazeView w) {
    this.screen = screen;
    this.maze = w;
    this.recorder = screen.getRecorder();
    this.level = screen.getLevel();
    this.timerLogic = screen.getTimerLogic();
  }


  /**
   * method for recorder to use to replay games.
   *
   * @param keyCode is the action
   */
  public void playAction(int keyCode) {
    // move up
    if (keyCode == KeyEvent.VK_W) {
      sound.playMove();
      screen.getGame().getChap().move(Direction.up, screen.getGame().getGameMaze());
    }
    // move left
    if (keyCode == KeyEvent.VK_A) {
      sound.playMove();
      screen.getGame().getChap().move(Direction.left, screen.getGame().getGameMaze());
    }
    // move right
    if (keyCode == KeyEvent.VK_D) {
      sound.playMove();
      screen.getGame().getChap().move(Direction.right, screen.getGame().getGameMaze());
    }
    // move down
    if (keyCode == KeyEvent.VK_S) {
      sound.playMove();
      screen.getGame().getChap().move(Direction.down, screen.getGame().getGameMaze());
    }

    maze.repaint();
  }
  
  /**
   * if a key is pressed perform an action based on the key keys with 'ctrl' are
   * not movement based actions.
   */
  public void keyPressed(KeyEvent e) {
    int keyCode = e.getKeyCode();
    if (!screen.getIsRecordedLevel()) {
      // if game is playing and player has not moved this tick
      if (!isGamePaused && !moved()) {
        // player has moved and record the action
        setMoved(true);
        recorder.recordAction(keyCode, timerLogic.getTick());
        i++;

        // movements, WASD keys for up, down, left, right
        if (keyCode == KeyEvent.VK_W || keyCode == KeyEvent.VK_UP) {
          level.getSound().playMove();
          screen.getGame().getChap().move(Direction.up, screen.getGame().getGameMaze());
        }

        if (keyCode == KeyEvent.VK_A || keyCode == KeyEvent.VK_LEFT) {
          level.getSound().playMove();
          screen.getGame().getChap().move(Direction.left, screen.getGame().getGameMaze());
        }

        if (keyCode == KeyEvent.VK_D || keyCode == KeyEvent.VK_RIGHT) {
          level.getSound().playMove();
          screen.getGame().getChap().move(Direction.right, screen.getGame().getGameMaze());
        }

        if (keyCode == KeyEvent.VK_S || keyCode == KeyEvent.VK_DOWN) {
          level.getSound().playMove();
          screen.getGame().getChap().move(Direction.down, screen.getGame().getGameMaze());
        }
      }

      // pause the game and create a popup saying the game is paused
      if (keyCode == KeyEvent.VK_SPACE) {
        if (!isGamePaused) {
          isGamePaused = true;
          time = false;
          JOptionPane.showMessageDialog(null, "Game Paused", "Press 'esc' to continue",
              JOptionPane.INFORMATION_MESSAGE);
          recorder.stopRecording();
        }
      }
      // unpause the game if its paused
      if (keyCode == KeyEvent.VK_ESCAPE) {
        if (isGamePaused) {
          isGamePaused = false;
          time = true;
          recorder.continueRecording();
        }
      }

      // redraw the screen
      maze.repaint();
      // if control is down its not a movement action
      if (e.isControlDown()) {
        nonMovement(keyCode, e);
      }
    }
  }

  /**
   * for controls that do not affect the state of the game. 
   *
   * @param keyCode the key that is pressed.
   * @param e       the keyEvent to check if control is down.
   */
  public void nonMovement(int keyCode, KeyEvent e) {
    // quit game
    if (e.isControlDown() && keyCode == KeyEvent.VK_X) {
      recorder.stopRecording();
      exit();
    }
    // save game
    if (e.isControlDown() && keyCode == KeyEvent.VK_S) {
      level.save();
    }
    // load game
    if (e.isControlDown() && keyCode == KeyEvent.VK_R) {
      level.loadGame(screen);
    }
    // start level 1
    if (e.isControlDown() && keyCode == KeyEvent.VK_1) {
      screen.getRecorder().clearCurrent(2);
      level.setLevel(1);
      timerLogic.getGameTimer().restart();
      timerLogic.setCurrent(0);
      timerLogic.resetTimer();
      screen.newGame(level.changeLevel(level.getLevel()));
      screen.getTimer().restart();
    }
    // start level 2
    if (e.isControlDown() && keyCode == KeyEvent.VK_2) {
      screen.getRecorder().clearCurrent(2);
      level.setLevel(2);
      timerLogic.getGameTimer().restart();
      timerLogic.resetTimer();
      screen.newGame(level.changeLevel(level.getLevel()));
      screen.getTimer().restart();
    }
  }

  public boolean isRecordingPlaying() {
    return isRecordingPlaying;
  }

  public void setRecordingPlaying(boolean b) {
    this.isRecordingPlaying = b;
  }

  public boolean getTime() {
    return time;
  }

  public void keyTyped(KeyEvent e) {
  }

  public void keyReleased(KeyEvent e) {
  }

  /**
   * close the entire game.
   */
  public void exit() {
    System.exit(0);
  }

  public void setTime(boolean b) {
    this.time = b;
  }
  
  /**
   * check if the player has moved.
   *
   * @return hasMoved
   */
  public boolean moved() {
    return hasMoved;
  }

  public void setMoved(boolean b) {
    this.hasMoved = b;
  }

}