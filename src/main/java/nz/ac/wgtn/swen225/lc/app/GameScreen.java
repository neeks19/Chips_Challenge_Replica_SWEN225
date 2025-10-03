package nz.ac.wgtn.swen225.lc.app;

import java.awt.event.*;
import javax.swing.*;
import nz.ac.wgtn.swen225.lc.domain.*;
import nz.ac.wgtn.swen225.lc.renderer.MazeView;
import nz.ac.wgtn.swen225.lc.recorder.*;
import nz.ac.wgtn.swen225.lc.persistence.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.HashMap;
import java.awt.*;

public class GameScreen extends JFrame implements ActionListener {
	int timerSpeed = 100;
	Save s = new Save();
	Load l = new Load();
	Game g;
	Recorder r = new Recorder();
	Controller c;
	MazeView mazeView;
	LevelHandler level;
	
	//inventory
	JPanel inventory;
	InventoryDisplay inventoryDisplay = new InventoryDisplay();

	boolean isRecordedLevel;
	Recording recordingToPlay;
	
	private Timer gameTimer;
	
	JPanel rightPanel;
	
	//menubar items
	private JMenuBar menuBar;
	private JMenu settings;
	private JMenuItem home;
	private JMenuItem loadGame;
	private JMenuItem saveGame;
	private JMenuItem exitGame;
	
	//time items
	static int second = 0;
	static int currentTime = 0;
	private JLabel timerLabel;
	private int update = 0;
	
	//record items
	private JButton saveRecordButton;
	private JButton loadRecordButton;
	
	//save and load buttons
	private JButton saveGameButton;
	private JButton loadGameButton;
	
	
	//Game Screen 
	public GameScreen(Game g, LevelHandler level) {
		mazeView = new MazeView(g);
		currentTime = 0;
		this.g = g;
		this.level = level;
		this.isRecordedLevel = false;
		create();
	}
	
	public GameScreen(Game g, LevelHandler level, boolean isRecordedLevel, Recording record) {
		mazeView = new MazeView(g);
		System.out.println(record.getActions());
		System.out.println("n");
		currentTime = 0;
		this.g = g;
		this.level = level;
		this.isRecordedLevel = isRecordedLevel;
		this.recordingToPlay = record;
		create();
	}

	public Recording getRecordingToPlay() {
		return recordingToPlay;
	}
	
	public boolean getIsRecordedLevel() {
		return isRecordedLevel;
	}

	//create the visuals, menu bar and start recording
	public void create() {
		r.startRecording(level.getLevel());
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
	    setSize(1200,800);
	    setLayout(new BorderLayout());
	    setupMenu();
		r.clearCurrent(level.getLevel());
	    //create a controller with this game and mazeview
		if (!isRecordedLevel) {
	    c  = new Controller(this, mazeView);
		} else {
			c = new Controller(this, mazeView, isRecordedLevel);
		}
	    add(mazeView, BorderLayout.CENTER);

	    mazeView.setFocusable(true);
	    mazeView.requestFocusInWindow();
	    mazeView.addKeyListener(c);
	    
	    createPanels();

	    this.setJMenuBar(menuBar);
	    setVisible(true);
	    
	    startTimer();
	}
	
	//create the menubar
	public void setupMenu() {
		menuBar = new JMenuBar();
		settings = new JMenu("Settings");
		home = new JMenuItem("Home");
		loadGame = new JMenuItem("Load");
		saveGame = new JMenuItem("Save");
		exitGame = new JMenuItem("Exit");
		
		home.addActionListener(this);
		loadGame.addActionListener(this);
		saveGame.addActionListener(this);
		exitGame.addActionListener(this);

		settings.add(home);
		settings.add(loadGame);
		settings.add(saveGame);
		settings.add(exitGame);
		
		menuBar.add(settings);	
    }
	//create the timer, ticks every 100ms, updates timer every 10 ticks
	private void startTimer() {
	    gameTimer = new Timer(timerSpeed, e -> {
	    	if (c.getTime()) {
	    		inventoryDisplay.updateInventory(inventory, g);
	    		
	    		
	    		update++;
	    		mazeView.updateGame(g);
	    		mazeView.repaint();
	    		if (isRecordedLevel) { 
	    			c.playRecording(recordingToPlay);
	    		}
	    		if (c.isRecordingPlaying()) {
	    			c.playRecording(r.getCurrent()); }
	    		if (update >= 10) { 
	    			updateTime();
	    			
	    			//System.out.println("Chap =" + g.getChap().getX());
	    			}
	    	}
	    }); gameTimer.start();
	}

	//update time
	public void updateTime() {
		if (level.game().isLevelComplete() && level.getLevel() == 0) {
			level.level2();
        	gameTimer.stop(); 
        	currentTime = 0;
        	this.dispose(); 
		}
		
		if (level.game().isLevelComplete() && level.getLevel() == 1) {
			System.out.println("GOOD GAME");
        	gameTimer.stop(); 
        	currentTime = 0;
        	this.dispose(); 
		}
		
		update = 0;
		currentTime++;
		
        timerLabel.setText("Time: " + (60 - currentTime) + "s");
        
        if (currentTime >= 60) { 
        	MenuScreen m = new MenuScreen(); 
        	gameTimer.stop(); 
        	currentTime = 0;
        	this.dispose(); 
        }
	}
	
	//getters
	public Game getGame() {
		return this.g;
	}
	public MazeView getMazeView() {
		return this.mazeView;
	}
	
	public Recorder getRecorder() {
		return this.r;	}
	
	public int getUpdate() { return (currentTime * 10) +update; }
	public int getCurrent() { return currentTime; }
	
	public void resetTimer() { 
		this.g = new Game(); 
		currentTime = 0; 
		update = 0; 
	}
	
	public void save() {s.save(g);}

	
	
	//buttons on the menubar
	@Override
	public void actionPerformed(ActionEvent e) {
		if (e.getSource()==home) {
			new MenuScreen();
			gameTimer.restart();
			this.dispose();
			c.setTime(false);
		}
		if (e.getSource()==loadGame) {
		    level.loadGame();
		    }
		if (e.getSource()==saveGame) {
			s.save(g);
			}
		if (e.getSource()==exitGame) {LevelHandler.exit();}
		
		//recording buttons
		if (e.getSource()==saveRecordButton) {
			r.saveRecordingToFile();
			mazeView.requestFocusInWindow();
		}
		if (e.getSource()==loadRecordButton) {
			this.dispose();
			gameTimer.stop();
			level.startRecordedLevel();
		}
		
		//save/load buttons
		if (e.getSource()==saveGameButton) {
			s.save(g);
			mazeView.requestFocusInWindow();
		}
		if (e.getSource()==loadGameButton) {
			this.dispose();
			gameTimer.stop();
			level.loadGame();
			mazeView.requestFocusInWindow();
		}
	}
	
	public void createPanels() {
	    //right side panel
	    rightPanel = new JPanel(new FlowLayout());
	    rightPanel.setPreferredSize(new Dimension(200, 0));
	    //time stuff
	    timerLabel = new JLabel("Time: " + currentTime + "s");
	    timerLabel.setFont(new Font("Arial", Font.BOLD, 20));
	    rightPanel.add(timerLabel);
	    //record stuff
	    saveRecordButton = new JButton("Save Recording");
	    saveRecordButton.addActionListener(this);
	    rightPanel.add(saveRecordButton);
	    loadRecordButton = new JButton("Load Recording");
	    loadRecordButton.addActionListener(this);
	    rightPanel.add(loadRecordButton);
	    
	    //save/load stuf
	    saveGameButton = new JButton("Save game");
	    saveGameButton.addActionListener(this);
	    rightPanel.add(saveGameButton);
	    loadGameButton = new JButton("Load game");
	    loadGameButton.addActionListener(this);
	    rightPanel.add(loadGameButton);
	    
	    //inventory
	    inventory = new JPanel(new GridLayout(2,4,1,1));
	    inventory.setPreferredSize(new Dimension(200,100));
	    
	    for (int i = 0; i < 8; i++) {
	    	JLabel square = new JLabel();
	    	square.setPreferredSize(new Dimension(40,40));
	    	square.setHorizontalAlignment(SwingConstants.CENTER);
	    	square.setBorder(BorderFactory.createLineBorder(Color.BLACK));
	    	inventory.add(square);
	    }
	    rightPanel.add(inventory,BorderLayout.SOUTH);
	    
	    //add rightPanel to screen
	    add(rightPanel, BorderLayout.EAST);
	}
	
	public void changeTimer(int num) {
		timerSpeed += num;
	}
	public int getTimer() { return timerSpeed; }
	public Timer getGameTimer() { return gameTimer; }
}