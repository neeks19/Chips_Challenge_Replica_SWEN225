package nz.ac.wgtn.swen225.lc.app;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GridLayout;
import javax.swing.*;
import nz.ac.wgtn.swen225.lc.domain.Game;
import nz.ac.wgtn.swen225.lc.recorder.Recorder;
import nz.ac.wgtn.swen225.lc.recorder.Recording;
import nz.ac.wgtn.swen225.lc.recorder.RecordingPlayer;
import nz.ac.wgtn.swen225.lc.renderer.MazeView;

/**
 *
 * this creates a window for the game to be played includes game panel and side.
 * panel (timer, inventory and buttons)
 */
public class GameScreen extends JFrame {
  private Game g;
  private Recorder r = new Recorder();
  private Controller c;
  private MazeView mazeView;
  private LevelHandler level;
  private GameListener actions;
  // inventory
  private JPanel inventory;
  private InventoryDisplay inventoryDisplay = new InventoryDisplay();

  private JPanel rightPanel, bottomPanel;

  // time items
  private TimerLogic timerLogic;
  private JLabel timerLabel;

  // record items
  private RecordingPlayer rp;
  private Recording recordingToPlay;
  boolean isRecordedLevel;
  public JButton saveRecordButton, loadRecordButton, recordPause, recordPlay, slowDown, speedUp, back, forward,
      menuButton;
  private JPanel speed, goBack;

  // save and load buttons
  public JButton loadGameButton, saveGameButton;

  /**
   * create GameScreen
   * 
   * @param g
   * @param level
   */
  public GameScreen(Game g, LevelHandler level) {
    mazeView = new MazeView(g);
    this.g = g;
    this.level = level;
    this.isRecordedLevel = false;
    this.timerLogic = new TimerLogic(this);
    this.actions = new GameListener(this, r, level);
    this.c = new Controller(this, mazeView, isRecordedLevel);
    create();
  }

  /**
   * creating a GameScreen for recorded levels
   * 
   * @param g
   * @param level
   * @param isRecordedLevel
   * @param record
   */
  public GameScreen(Game g, LevelHandler level, boolean isRecordedLevel, Recording record) {
    mazeView = new MazeView(g);
    this.g = g;
    this.level = level;
    this.isRecordedLevel = isRecordedLevel;
    this.recordingToPlay = record;
    this.timerLogic = new TimerLogic(this);
    this.c = new Controller(this, mazeView, isRecordedLevel);
    this.rp = new RecordingPlayer(this);
    this.actions = new GameListener(this, r, level, rp);
    
    create();
   
    this.rp.playRecording(record);
  }

  /**
   * creates the window for the game
   * 
   */
  public void create() {

    getRecorder().clearCurrent(1);

    setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    setSize(765, 785);
    setLayout(new BorderLayout());

    r.startRecording(level.getLevel());
    r.clearCurrent(level.getLevel());
    createPanels();
    setVisible(true);

    timerLogic.startTimer();

    add(mazeView, BorderLayout.CENTER);

    mazeView.setFocusable(true);
    mazeView.requestFocusInWindow();
    mazeView.addKeyListener(c);

  }

  /**
   * creates the side panel for the game which - holds buttons (changes depending
   * on if the level is recorded) - holds timer - holds inventory visuals
   */
  public void createPanels() {
    // right side panel
    rightPanel = new JPanel(new GridLayout(6, 1, 1, 1));
    rightPanel.setPreferredSize(new Dimension(200, 0));
    // time stuff
    timerLabel = new JLabel();
    timerLabel.setText(
        "Level: " + level.getLevel() + " " + "Time: " + (60 - timerLogic.getCurrent()) + "s");
    timerLabel.setFont(new Font("Arial", Font.BOLD, 20));
    rightPanel.add(timerLabel);

    // use different buttons if level is recorded
    if (!getIsRecordedLevel()) {
      playLevel();
    } else {
      recordedLevel();
    }

    bottomPanel = new JPanel(new GridLayout(1, 6, 1, 1));
    bottomPanel.setPreferredSize(new Dimension(0, 200));

    // create inventory
    inventory = createInventory();
    bottomPanel.add(inventory);

    // add rightPanel to screen
    add(rightPanel, BorderLayout.EAST);
    add(bottomPanel, BorderLayout.SOUTH);
  }

  /**
   * creates a 2x4 inventory using gridLayout
   */
  public JPanel createInventory() {
    JPanel inventory = new JPanel(new GridLayout(2, 4, 1, 1));
    inventory.setPreferredSize(new Dimension(200, 100));

    for (int i = 0; i < 8; i++) {
      JLabel square = new JLabel();
      square.setPreferredSize(new Dimension(40, 40));
      square.setHorizontalAlignment(SwingConstants.CENTER);
      square.setBorder(BorderFactory.createLineBorder(Color.BLACK));
      inventory.add(square);
    }
    return inventory;
  }

  /**
   * adds buttons to the levels this is a playable level so have different buttons
   */
  public void playLevel() {
    // record stuff
    saveRecordButton = createButton("Save Recording");
    loadRecordButton = createButton("Load Recording");
    // save/load stuff
    saveGameButton = createButton("Save game");
    loadGameButton = createButton("Load game");

    menuButton = createButton("Menu");

    rightPanel.add(saveRecordButton);
    rightPanel.add(loadRecordButton);
    rightPanel.add(saveGameButton);
    rightPanel.add(loadGameButton);
    rightPanel.add(menuButton);
  }

  /**
   * add buttons to the level this is a recorded level so have different buttons
   */
  public void recordedLevel() {
    recordPause = createButton("Pause Game");
    recordPlay = createButton("Play Game");
    rightPanel.add(recordPause);
    rightPanel.add(recordPlay);

    speed = new JPanel(new GridLayout(1, 2, 1, 1));
    slowDown = createButton("<<");
    speedUp = createButton(">>");
    
    goBack = new JPanel(new GridLayout(1,2,1,1));
    back = createButton("Back");
    forward = createButton("Forward");
    
    goBack.add(back);
    goBack.add(forward);

    speed.add(slowDown);
    speed.add(speedUp);
    rightPanel.add(speed);
    rightPanel.add(goBack);
  }

  /**
   * method for creating cleaner buttons
   *
   * @param text for the text inside the button
   * @return a JButton
   */
  private JButton createButton(String text) {
    JButton btn = new JButton(text);
    btn.addActionListener(actions);
    btn.setFocusPainted(false);
    btn.setFont(new Font("Arial", Font.BOLD, 18));
    btn.setBackground(new Color(150, 150, 150));
    btn.setForeground(Color.WHITE);
    btn.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
    return btn;
  }

  // getters and setters
  public Recording getRecordingToPlay() {
    return recordingToPlay;
  }

  public boolean getIsRecordedLevel() {
    return isRecordedLevel;
  }

  // get GameScreen items
  public LevelHandler getLevel() {
    return level;
  }

  public Game getGame() {
    return this.g;
  }

  public MazeView getMazeView() {
    return this.mazeView;
  }

  public Recorder getRecorder() {
    return this.r;
  }

  public Controller getController() {
    return this.c;
  }

  public JPanel getInventory() {
    return this.inventory;
  }

  public InventoryDisplay getInventoryDisplay() {
    return this.inventoryDisplay;
  }

  public JLabel getTimerLabel() {
    return this.timerLabel;
  }

  public RecordingPlayer getRp() {
    return rp;
  }

  /**
   * change the game.
   *
   * @param g game
   */
  public void newGame(Game g) {
    this.g = g;
  }

  public Timer getTimer() {
    return timerLogic.getGameTimer();
  }

  public TimerLogic getTimerLogic() {
    return timerLogic;
  }
  
}