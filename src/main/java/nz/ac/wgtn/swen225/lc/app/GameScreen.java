package nz.ac.wgtn.swen225.lc.app;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.GridLayout;
import java.awt.Image;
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
 * 
 * @author Tomuri Keane, Student ID: 300662230
 */
public class GameScreen extends JFrame {
  private Game game;
  private Recorder recorder = new Recorder();
  private Controller controller;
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
   * create GameScreen.
   *
   * @param game  holds the game state
   * @param level what the level is
   */
  public GameScreen(Game game, LevelHandler level) {

    mazeView = new MazeView(game);
    this.game = game;
    this.level = level;
    this.isRecordedLevel = false;
    this.timerLogic = new TimerLogic(this);
    this.actions = new GameListener(this, recorder, level);
    this.controller = new Controller(this, mazeView, isRecordedLevel);
    create();
  }

  /**
   * creating a GameScreen for recorded levels.
   *
   * @param game            holds the game state
   * @param level           tells what the current level is
   * @param isRecordedLevel plays recording if true
   * @param record          holds what the recording is
   */
  public GameScreen(Game game, LevelHandler level, boolean isRecordedLevel, Recording record) {
    mazeView = new MazeView(game);
    this.game = game;
    this.level = level;
    this.isRecordedLevel = isRecordedLevel;
    this.recordingToPlay = record;
    this.timerLogic = new TimerLogic(this);
    this.controller = new Controller(this, mazeView, isRecordedLevel);
    this.rp = new RecordingPlayer(this);
    this.actions = new GameListener(this, recorder, level, rp);
    
    create();
   
    this.rp.playRecording(record);
  }

  /**
   * creates the window for the game.
   * checks if should be a recorded level and starts the timer.
   */
  public void create() {

    getRecorder().clearCurrent(1);

    setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    setSize(765, 785);
    setLayout(new BorderLayout());

    recorder.startRecording(level.getLevel());
    recorder.clearCurrent(level.getLevel());
    createPanels();
    setVisible(true);
    setLocationRelativeTo(null);

    timerLogic.startTimer();

    add(mazeView, BorderLayout.CENTER);

    mazeView.setFocusable(true);
    mazeView.requestFocusInWindow();
    mazeView.addKeyListener(controller);

  }

  /**
   * creates the side panel for the game which - holds buttons (changes depending
   * on if the level is recorded) - holds timer - holds inventory visuals.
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
   * creates a 2x4 inventory using gridLayout.
   * adds a background.
   */
  public JPanel createInventory() {
    
    JPanel inventory = new JPanel(new GridLayout(2, 4, 1, 1)) {
      private Image background = new ImageIcon(
          getClass().getResource("/sprites/background.png")
      ).getImage();

      @Override
      protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        g.drawImage(background, 0, 0, getWidth(), getHeight(), this);
      }
    };

    inventory.setPreferredSize(new Dimension(200, 100));
    inventory.setOpaque(false);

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
   * adds buttons to the levels this is a playable level so have different buttons.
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
   * add buttons to the level this is a recorded level so have different buttons.
   */
  public void recordedLevel() {
    recordPause = createButton("Pause Game");
    recordPlay = createButton("Play Game");
    rightPanel.add(recordPause);
    rightPanel.add(recordPlay);

    speed = new JPanel(new GridLayout(1, 2, 1, 1));
    slowDown = createButton("<<");
    speedUp = createButton(">>");
    
    goBack = new JPanel(new GridLayout(1, 2, 1, 1));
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
   * method for creating cleaner buttons.
   *
   * @param text for the text inside the button
   * @return a JButton
   */
  private JButton createButton(String text) {
    JButton btn = new JButton(text);
    btn.addActionListener(actions);
    btn.setFocusPainted(false);
    btn.setFont(new Font("Arial", Font.BOLD, 18));
    btn.setBackground(new Color(255, 250, 0));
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
    return this.game;
  }

  public MazeView getMazeView() {
    return this.mazeView;
  }

  public Recorder getRecorder() {
    return this.recorder;
  }

  public Controller getController() {
    return this.controller;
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
    this.game = g;
  }

  public Timer getTimer() {
    return timerLogic.getGameTimer();
  }

  public TimerLogic getTimerLogic() {
    return timerLogic;
  }
  
}