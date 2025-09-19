package nz.ac.wgtn.swen225.lc.app;

import java.awt.event.*;
import javax.swing.*;
import nz.ac.wgtn.swen225.lc.domain.*;
import java.awt.*;

public class GameScreen extends JFrame implements ActionListener {
	JMenuBar menuBar;
	JMenu settings;
	JMenuItem home;
	JMenuItem loadGame;
	JMenuItem saveGame;
	JMenuItem exitGame;
	private static Timer gametime;
	
	public void pause() {}
	public GameScreen() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setSize(1200,800);
		setLayout(new FlowLayout());
		Controller c = new Controller();
		addKeyListener(c);
		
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
		
		this.setJMenuBar(menuBar);
		setVisible(true);
	}
	
	@Override
	public void actionPerformed(ActionEvent e) {
		if (e.getSource()==home) {new MenuScreen(); this.dispose();}
		if (e.getSource()==loadGame) {
		    LevelHandler levelHandler = new LevelHandler();
		    levelHandler.loadGame();
		    }
		if (e.getSource()==saveGame) {
			LevelHandler levelHandler = new LevelHandler();
			levelHandler.save();
			}
		if (e.getSource()==exitGame) {LevelHandler.exit();}
	}
	
	private static void time() {
		gametime = new Timer(1000, new ActionListener() {

			@Override
			public void actionPerformed(ActionEvent e) {
				
			}});
		gametime.start();
	}
}
