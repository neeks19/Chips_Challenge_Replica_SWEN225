package nz.ac.wgtn.swen225.lc.app;

import java.awt.*;
import java.io.*;
import javax.swing.*;

import nz.ac.wgtn.swen225.lc.domain.Chap;
import nz.ac.wgtn.swen225.lc.domain.Game;

public class MenuScreen extends JFrame {
	LevelHandler levelHandler = new LevelHandler();
    Dimension buttonSize = new Dimension(200, 50);

    public MenuScreen() {
    	
    	setFocusable(true);
    	requestFocusInWindow();

    	//Generate application window
        setTitle("Chip's Challenge");
        setSize(800, 600);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        //Create panel 1 column 20 px apart
        JPanel panel = new JPanel(new GridLayout(0,1,0,20));

        //Add game title to panel
        JLabel title = new JLabel("Chip's Challenge", SwingConstants.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 36));
        panel.add(title);
        
        //Add start button to panel
        JButton startBtn = new JButton("Start");
        startBtn.setPreferredSize(buttonSize);
        panel.add(startBtn);

        //Add load game button to panel
        JButton loadBtn = new JButton("Load Game");
        loadBtn.setPreferredSize(buttonSize);
        panel.add(loadBtn);
        
        //Add quit button
        JButton quitBtn = new JButton("Quit");
        quitBtn.setPreferredSize(buttonSize);
        panel.add(quitBtn);
        
        startBtn.addActionListener(e -> startLevel() );
        loadBtn.addActionListener(e -> loadGame());
        quitBtn.addActionListener(e -> exit());

        JButton loadRecBtn = new JButton("Load Recording");
        loadRecBtn.setPreferredSize(buttonSize);
        panel.add(loadRecBtn);
        
        loadRecBtn.addActionListener(e -> loadRecording());
        
        //Add panel to window
        add(panel, BorderLayout.CENTER);
        setVisible(true);
    }
    public void loadRecording() {
    	levelHandler.startRecordedLevel();
    }

    public void startLevel() {
    	levelHandler.startLevel();
    	this.dispose();
    }
    public void loadGame() {
    	levelHandler.loadGame();
    }
    public void exit() {LevelHandler.exit();}
}
