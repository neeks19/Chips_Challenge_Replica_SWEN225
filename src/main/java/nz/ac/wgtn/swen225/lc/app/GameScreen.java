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
	Recorder r = new Recorder();
	Controller c;
	MazeView mazeView;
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
	
	public void pause() {}
	public GameScreen(Game g) {System.out.println(g.getGameMaze()); this.g = g; create(); }
	public GameScreen() { g = new Game(); create();}
	
	public void create() {
		r.startRecording();
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
	    setSize(1200,800);
	    setLayout(new BorderLayout());
	    setupMenu();
	    mazeView = new MazeView(g);
	    c  = new Controller(this, mazeView);
	    add(mazeView, BorderLayout.CENTER);

	    addKeyListener(c);


	    JPanel rightPanel = new JPanel(new FlowLayout());
	    rightPanel.setPreferredSize(new Dimension(200, 0));
	    timerLabel = new JLabel("Time: " + currentTime + "s");
	    timerLabel.setFont(new Font("Arial", Font.BOLD, 20));
	    rightPanel.add(timerLabel);
	    add(rightPanel, BorderLayout.EAST);

	    this.setJMenuBar(menuBar);
	    setVisible(true);
	    startTimer();
	}
	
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
	
	private void startTimer() {
	    new Timer(100, e -> {
	    	if (c.getTime()) {
	    		
	    		update++;
	    		mazeView.updateGame(g);
	    		mazeView.repaint();
	    		if (update >= 10) { 
	    			updateTime();
	    			
	    			//System.out.println("Chap =" + g.getChap().getX());
	    			}
	    	}
	    }).start();
	}
	
	public void updateTime() {
		update = 0;
		currentTime++;
        timerLabel.setText("Time: " + currentTime + "s");
	}
	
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
	
	public void save() {s.save(g);}

	
}