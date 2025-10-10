package nz.ac.wgtn.swen225.lc.app;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.Timer;
import nz.ac.wgtn.swen225.lc.recorder.Recorder;
import nz.ac.wgtn.swen225.lc.recorder.RecordingPlayer;
import nz.ac.wgtn.swen225.lc.renderer.MazeView;

/**
 * add actions to pressed buttons during game.
 * @author Tomuri Keane, Student ID: 300662230
 */
public class GameListener implements ActionListener {
  private GameScreen screen;
  private Recorder recorder;
  private LevelHandler level;
  private RecordingPlayer rp;

  /**
   * GameListener constructor.
   *
   * @param screen   the GameScreen / visuals of game
   * @param recorder for recording buttons
   * @param level    for save and load buttons.
   */
  public GameListener(GameScreen screen, Recorder recorder, LevelHandler level) {
    this.screen = screen;
    this.recorder = recorder;
    this.level = level;
  }
  
  /**
   * gameListener constructor.
   *
   * @param screen the GameScreen / visuals of game
   * @param recorder for recording buttons
   * @param level for save and load buttons
   * @param rp for playing recorder
   */
  public GameListener(GameScreen screen,
      Recorder recorder, LevelHandler level, RecordingPlayer rp) {
    
    this.screen = screen;
    this.recorder = recorder;
    this.level = level;
    this.rp = rp;
  }


  @Override
  public void actionPerformed(ActionEvent e) {
    Object src = e.getSource();
    Timer gameTimer = screen.getTimer();
    MazeView mazeView = screen.getMazeView();

    if (src == screen.saveGameButton) {
      // if saveGame was pressed then stop timer, save game, start timer
      gameTimer.stop();
      level.save();
      mazeView.requestFocusInWindow();
      gameTimer.start();
      
    } else if (src == screen.loadGameButton) { 
      // if loadGame was pressed, stop timer, load game, start timer
      gameTimer.stop();
      level.loadGame(screen);
      mazeView.requestFocusInWindow();
      gameTimer.start();
      
    } else if (src == screen.saveRecordButton) {
      // if saveRecording was pressed, stop timer, save recording, start timer
      gameTimer.stop();
      recorder.saveRecordingToFile();
      mazeView.requestFocusInWindow();
      gameTimer.start();
      
    } else if (src == screen.loadRecordButton) {
      // if loadRecording was pressed, stop timer, load recording, delete this screen
      if (level.getData() != null) {
          gameTimer.stop();
          level.startRecordedLevel();
          screen.dispose();
      }
    
    } else if (src == screen.back) {
      //moves backwards in the recording
      rp.stepBackward();
    	
    } else if (src == screen.forward) {
      //plays next action in recording
      rp.stepForward();
      
    } else if (src == screen.recordPause) {
      //if pause is pressed recording is paused
      rp.pause();
      
    } else if (src == screen.recordPlay) {
      //if play is pressed recording will play
      rp.play();
      
    } else if (src == screen.slowDown) {
      //if slowdown is pressed recording will slow down
      rp.slowDown();
      
    } else if (src == screen.speedUp) {
      //if speedup is press recording will speed up
      rp.speedUp();
      
    } else if (src == screen.menuButton) {
      //go back to menu
      new MenuScreen();
      level.stopAmbient();
      gameTimer.stop();
      screen.dispose();
      
    }
  }
}
