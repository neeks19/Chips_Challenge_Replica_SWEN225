package nz.ac.wgtn.swen225.lc.app;

import java.awt.event.*;
import javax.swing.*;
import nz.ac.wgtn.swen225.lc.domain.*;
import nz.ac.wgtn.swen225.lc.renderer.MazeView;
import nz.ac.wgtn.swen225.lc.recorder.*;
import nz.ac.wgtn.swen225.lc.persistence.*;

import java.awt.*;

public class GameScreen extends JFrame implements ActionListener {
	Save s = new Save();
	Game g;
	Game firstGame;
	Recorder r = new Recorder();
	Controller c;
	MazeView mazeView;
	LevelHandler l = new LevelHandler();
	
	JPanel rightPanel;
	
	private JMenuBar menuBar;
	
	private JMenu settings;
	
	private JMenuItem home;
	private JMenuItem loadGame;
	private JMenuItem saveGame;
	private JMenuItem exitGame;
	
	static int second = 0;
	static int currentTime = 0;
	
	private JLabel timerLabel;
	
	private int update = 0;
	
	//Game Screen 
	public GameScreen(Game g) {System.out.println(g.getGameMaze()); this.g = g; create(); firstGame = l.game(); }
	public GameScreen() { g = new Game(); firstGame = new Game(); create();}
	
	//create the visuals, menu bar and start recording
	public void create() {
		r.startRecording();
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
	    setSize(1200,800);
	    setLayout(new BorderLayout());
	    setupMenu();
	    mazeView = new MazeView(g);
	    //create a controller with this game and mazeview
	    c  = new Controller(this, mazeView);
	    add(mazeView, BorderLayout.CENTER);

	    addKeyListener(c);
	    rightPanel = new JPanel(new FlowLayout());
	    rightPanel.setPreferredSize(new Dimension(200, 0));
	    timerLabel = new JLabel("Time: " + currentTime + "s");
	    timerLabel.setFont(new Font("Arial", Font.BOLD, 20));
	    rightPanel.add(timerLabel);
	    add(rightPanel, BorderLayout.EAST);

	    this.setJMenuBar(menuBar);
	    setVisible(true);
	    startTimer();
	}
	
	//buttons on the menubar
	@Override
	public void actionPerformed(ActionEvent e) {
		if (e.getSource()==home) {new MenuScreen(); this.dispose();}
		if (e.getSource()==loadGame) {
		    LevelHandler levelHandler = new LevelHandler();
		    levelHandler.loadGame();
		    }
		if (e.getSource()==saveGame) {
			save();
			//levelHandler.save();
			}
		if (e.getSource()==exitGame) {LevelHandler.exit();}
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
	    new Timer(100, e -> {
	    	if (c.getTime()) {
	    		
	    		update++;
	    		mazeView.updateGame(g);
	    		mazeView.repaint();
	    		if (c.isRecording()) { c.playRecording(r.getCurrent()); }
	    		if (update >= 10) { 
	    			updateTime();
	    			
	    			//System.out.println("Chap =" + g.getChap().getX());
	    			}
	    	}
	    }).start();
	}
	//update time
	public void updateTime() {
		update = 0;
		currentTime++;
        timerLabel.setText("Time: " + (60 - currentTime) + "s");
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
	
	public void resetTimer() {g = firstGame; currentTime = 0; update = 0; }
	
	public void save() {s.save(g);}

	
}