package nz.ac.wgtn.swen225.lc.app;

import java.awt.event.*;
import javax.swing.*;
import nz.ac.wgtn.swen225.lc.domain.*;
import nz.ac.wgtn.swen225.lc.renderer.MazeView;
import nz.ac.wgtn.swen225.lc.recorder.*;
import nz.ac.wgtn.swen225.lc.persistence.*;
import java.util.ArrayList;
import java.util.EventObject;
import java.util.List;
import java.util.Map;
import java.util.HashMap;
import java.awt.*;

public class GameScreen extends JFrame implements ActionListener {
	boolean hasMoved = false;
	
	private int timerSpeed = 125;
	private Save s = new Save();
	private Load l = new Load();
	private Game g;
	private Recorder r = new Recorder();
	private Controller c;
	private MazeView mazeView;
	private LevelHandler level;
	
	private RecordingPlayer rp;
	
	//inventory
	private JPanel inventory;
	private InventoryDisplay inventoryDisplay = new InventoryDisplay();
	
	private JPanel rightPanel;
	
	//time items
	private TimerLogic timerLogic;
	private Timer gameTimer;
	private JLabel timerLabel;
	private int second = 0;
	private int currentTime = 0;
	protected int tick = 0;
	
	//record items
	boolean isRecordedLevel;
	Recording recordingToPlay;
	private JButton saveRecordButton, loadRecordButton, recordPause, recordPlay, slowDown, speedUp;
	private JPanel speed;
	
	//save and load buttons
	private JButton saveGameButton, loadGameButton;
	
	
	//Game Screen 
	public GameScreen(Game g, LevelHandler level) {
		mazeView = new MazeView(g);
		currentTime = 0;
		this.g = g;
		this.level = level;
		this.isRecordedLevel = false;
		this.timerLogic = new TimerLogic(this);
		create();
	}
	
	public GameScreen(Game g, LevelHandler level, boolean isRecordedLevel, Recording record) {
		mazeView = new MazeView(g);
		currentTime = 0;
		this.g = g;
		this.level = level;
		this.isRecordedLevel = isRecordedLevel;


		this.recordingToPlay = record;
		this.timerLogic = new TimerLogic(this);

		create();
		rp = new RecordingPlayer(this);
		rp.playRecording(record);
	}

	//create the visuals, menu bar and start recording
	public void create() {
		r.startRecording(level.getLevel());
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
	    setSize(1200,800);
	    setLayout(new BorderLayout());
		r.clearCurrent(level.getLevel());
	    createPanels();
	    setVisible(true);
	    //create a controller with this game and mazeview
		if (!isRecordedLevel) {
	    c  = new Controller(this, mazeView);
		} else {
			c = new Controller(this, mazeView, isRecordedLevel);
		}
	    timerLogic.startTimer();
	    
	    add(mazeView, BorderLayout.CENTER);

	    mazeView.setFocusable(true);
	    mazeView.requestFocusInWindow();
	    mazeView.addKeyListener(c);
	    
	}
	

	
	public void createPanels() {
	    //right side panel
	    rightPanel = new JPanel(new GridLayout(6,1,1,1));
	    rightPanel.setPreferredSize(new Dimension(200, 0));
	    //time stuff
	    timerLabel = new JLabel();
	    timerLabel.setText("Level: "+ level.getLevel() + " " +"Time: " + (60 - currentTime) + "s");
	    timerLabel.setFont(new Font("Arial", Font.BOLD, 20));
	    rightPanel.add(timerLabel);
	    
	    if (!getIsRecordedLevel()) { 
	    	playLevel();}
	    else { recordedLevel(); }
	    
	    inventory = createInventory();
	    
	    rightPanel.add(inventory);
	    
	    //add rightPanel to screen
	    add(rightPanel, BorderLayout.EAST);
	}
	
	//buttons on the menubar
	@Override
	public void actionPerformed(ActionEvent e) {
		Object pressedButton = e.getSource();
		
		//save/load buttons
		if (pressedButton==saveGameButton) {
			s.save(g);
			mazeView.requestFocusInWindow();
		}
		if (pressedButton==loadGameButton) {
			this.dispose();
			gameTimer.stop();
			level.loadGame();
			mazeView.requestFocusInWindow();
		}
		
		//recorder buttons
		if (pressedButton==saveRecordButton) {
			gameTimer.stop();
			r.saveRecordingToFile();
			mazeView.requestFocusInWindow();
			gameTimer.start();
		}
		if (pressedButton==loadRecordButton) {
			this.dispose();
			gameTimer.stop();
			level.startRecordedLevel();
		}
		if (pressedButton==recordPause) {
		}
		if (pressedButton==recordPlay) {
		}
		if (pressedButton==speedUp) {
		}
		if (pressedButton==slowDown) {
		}
	}
	
	//getters/setters
	
	public JPanel createInventory() {
		JPanel inventory = new JPanel(new GridLayout(2,4,1,1));
	    inventory.setPreferredSize(new Dimension(200,100));
	    
	    for (int i = 0; i < 8; i++) {
	    	JLabel square = new JLabel();
	    	square.setPreferredSize(new Dimension(40,40));
	    	square.setHorizontalAlignment(SwingConstants.CENTER);
	    	square.setBorder(BorderFactory.createLineBorder(Color.BLACK));
	    	inventory.add(square);
	    } 
	    return inventory;
	}
	
	public void playLevel() {
	    //record stuff
	    saveRecordButton = createButton("Save Recording");
	    loadRecordButton = createButton("Load Recording");
	    //save/load stuff
	    saveGameButton = createButton("Save game");
	    loadGameButton = createButton("Load game");
	    
	    rightPanel.add(saveRecordButton);
	    rightPanel.add(loadRecordButton);
	    rightPanel.add(saveGameButton);
	    rightPanel.add(loadGameButton);
	}
	
	public void recordedLevel() {
		recordPause = createButton("Pause Game");	
		recordPlay = createButton("Play Game");
		rightPanel.add(recordPause);
		rightPanel.add(recordPlay);
		
		speed = new JPanel(new GridLayout(1,2,1,1));
		slowDown = createButton("<<");
		speedUp = createButton(">>");
		
		speed.add(slowDown);
		speed.add(speedUp);
		
		rightPanel.add(speed);
	}
	
	//create the timer, ticks every 100ms, updates timer every 10 ticks
	private void startTimer() {
	    gameTimer = new Timer(timerSpeed, e -> {
	    	if (c.getTime()) {
	    		inventoryDisplay.updateInventory(inventory, g);

	    		if(isRecordedLevel) {
	    			rp.update();
	    		}
	    		
	    		tick++;
	    		mazeView.updateGame(g);
	    		mazeView.repaint();
	    		setMoved(false);
	    		
	    		if (tick == 1 || tick == 3) {
    			for (Enemy enemy : g.getEnemies()) {
    				enemy.chasePlayer(g.getChap(), g.getGameMaze());
    				if (enemy.getX() == g.getChap().getX() && enemy.getY() == g.getChap().getY()) {
    					level.stopAmbient();
    					MenuScreen m = new MenuScreen();
    					gameTimer.restart();
    					gameTimer.stop();
    					this.dispose();
    					
    				}
    			}
	    		}
    			
	    		if (tick >= 4) { 
	    			updateTime();
	    			//System.out.println("Chap =" + g.getChap().getX());
	    			}
	    	}
	    }); gameTimer.start();
	}

	//update time
	public void updateTime() {
		if (level.game().isLevelComplete() && level.getLevel() == 0) {
			this.g = level.level1();
        	gameTimer.restart(); 
        	currentTime = 0;
		}
		
		if (level.game().isLevelComplete() && level.getLevel() == 1) {
			VictoryScreen s = new VictoryScreen(g, r);
        	gameTimer.stop(); 
        	currentTime = 0;
        	this.dispose(); 
		}
		tick = 0;
		currentTime++;
		
        timerLabel.setText("Level: "+ level.getLevel() + " " +"Time: " + currentTime + "s");
        
        if (currentTime >= 60) { 
        	MenuScreen m = new MenuScreen(); 
        	gameTimer.stop(); 
        	currentTime = 0;
        	this.dispose(); 
        }
	}

    private JButton createButton(String text) {
        JButton btn = new JButton(text);
        btn.addActionListener(this);
        btn.setFocusPainted(false);
        btn.setFont(new Font("Arial", Font.BOLD, 18));
        btn.setBackground(new Color(150, 150, 150));
        btn.setForeground(Color.WHITE);
        btn.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
        return btn;
    }

	
	public boolean moved() { return hasMoved; }
	public void setMoved(boolean b) { this.hasMoved = b; }
	
	public Recording getRecordingToPlay() { return recordingToPlay; }
	public boolean getIsRecordedLevel() { return isRecordedLevel; }
	
	//timer methods
	public void setTimer(Timer t) { this.gameTimer = t; }
	public int getUpdate() { return (currentTime * 10) +tick; }
	public int getCurrent() { return currentTime; }
	public void setCurrent(int num) { currentTime = num; }
	public int getTimer() { return timerSpeed; }
	public Timer getGameTimer() { return gameTimer; }
	
	public void update() {
		tick = 0;
		currentTime++;
	}
	
	public void resetTimer() { 
		this.g = new Game(); 
		currentTime = 0; 
		tick = 0; 
	}
	
	public void changeTimer(int num) {
		timerSpeed += num;
	}
	
	public void newGame(Game g) {
		this.g = g;
	    gameTimer.restart();
	}
	
	//get GameScreen items
	public LevelHandler getLevel() { return level; }
	public Game getGame() { return this.g; }
	public MazeView getMazeView() { return this.mazeView; }
	public Recorder getRecorder() { return this.r;	 }
	public Controller getController() { return this.c; }
	public JPanel getInventory() { return this.inventory; }
	public InventoryDisplay getInventoryDisplay() { return this.inventoryDisplay; }
	public JLabel getTimerLabel() { return this.timerLabel; }
	
	
	public void save() {s.save(g);}
}