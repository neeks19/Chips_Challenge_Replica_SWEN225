package nz.ac.wgtn.swen225.lc.app;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.Timer;
import nz.ac.wgtn.swen225.lc.recorder.Recorder;
import nz.ac.wgtn.swen225.lc.renderer.MazeView;

/**
 * add actions to pressed buttons during game.
 */
public class GameListener implements ActionListener {
  private GameScreen screen;
  private Recorder recorder;
  private LevelHandler level;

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
      level.loadGame();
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
      gameTimer.stop();
      level.startRecordedLevel();
      
    } else if (src == screen.back) {
      
    } else if (src == screen.forward) {
      
    }
    
    else if (src == screen.menuButton) {
      new MenuScreen();
      level.stopAmbient();
      gameTimer.stop();
      screen.dispose();
    }
  }
}
