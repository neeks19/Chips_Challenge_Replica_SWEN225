package nz.ac.wgtn.swen225.lc.app;

import nz.ac.wgtn.swen225.lc.domain.*;
import nz.ac.wgtn.swen225.lc.recorder.*;
import nz.ac.wgtn.swen225.lc.renderer.*;
import nz.ac.wgtn.swen225.lc.persistence.*;

import java.awt.event.*;
import javax.swing.*;

/**
 * add actions to pressed buttons during game
 */
public class GameListener implements ActionListener {
    private GameScreen screen;
    private Recorder recorder;
    private LevelHandler level;

    /**
     * 
     * @param screen, the GameScreen / visuals of game
     * @param recorder, for recording buttons
     * @param level, for save and load buttons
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
        
        //if saveGame was pressed then stop timer, save game, start timer
        if (src == screen.saveGameButton) {
            gameTimer.stop();
            level.save();
            mazeView.requestFocusInWindow();
            gameTimer.start();
        }
        //if loadGame was pressed, stop timer, load game, start timer
        else if (src == screen.loadGameButton) {
            gameTimer.stop();
            level.loadGame();
            mazeView.requestFocusInWindow();
            gameTimer.start();
        }
        //if saveRecording was pressed, stop timer, save recording, start timer
        else if (src == screen.saveRecordButton) {
            gameTimer.stop();
            recorder.saveRecordingToFile();
            mazeView.requestFocusInWindow();
            gameTimer.start();
        }
        //if loadRecording was pressed, stop timer, load recording, delete this screen
        else if (src == screen.loadRecordButton) {
            gameTimer.stop();
            level.startRecordedLevel();
            screen.dispose();
        }
        
        else if (src == screen.menuButton) {
        	new MenuScreen();
        	gameTimer.stop();
        	screen.dispose();
        }
    }
}
