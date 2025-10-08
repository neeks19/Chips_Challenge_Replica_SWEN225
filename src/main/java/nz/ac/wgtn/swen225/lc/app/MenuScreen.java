package nz.ac.wgtn.swen225.lc.app;

import java.awt.*;
import java.io.*;
import javax.swing.*;

import nz.ac.wgtn.swen225.lc.domain.Chap;
import nz.ac.wgtn.swen225.lc.domain.Game;

public class MenuScreen extends JFrame {
	LevelHandler levelHandler = new LevelHandler();
    Dimension buttonSize = new Dimension(200, 50);

    /**
     * create window for the menu
     * window contains game name, start, load, loadRecording and quit buttons
     */
    public MenuScreen() {
    	
    	setFocusable(true);
    	requestFocusInWindow();

    	//Generate application window
        setTitle("Chip's Challenge");
        setSize(1200, 800);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        //Create panel 1 column 20 px apart
        JPanel panel = new JPanel(new GridLayout(0,1,0,20));
        panel.setBorder(BorderFactory.createEmptyBorder(50,200,50,200));

        //Add game title to panel
        JLabel title = new JLabel("Chip's Challenge", SwingConstants.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 36));
        panel.add(title);
        
        //Add start button to panel
        JButton startBtn = createButton("Start");

        //Add load game button to panel
        JButton loadBtn = createButton("Load Game");
        
        //Add record button
        JButton loadRecBtn = createButton("Load Recording");
        
        //Add quit button
        JButton quitBtn = createButton("Quit");
        
        //when button is pressed do the buttons method
        startBtn.addActionListener(e -> startLevel() );
        loadBtn.addActionListener(e -> loadGame());
        loadRecBtn.addActionListener(e -> loadRecording());
        quitBtn.addActionListener(e -> exit());
        
        //add the buttons to the panel
        panel.add(startBtn);
        panel.add(loadBtn);
        panel.add(loadRecBtn);
        panel.add(quitBtn);
        
        //Add panel to window
        add(panel, BorderLayout.CENTER);
        setVisible(true);
    }
    
    /**
     * generate buttons that are more visually appealing
     * @param text is what the button says
     * @return
     */
    private JButton createButton(String text) {
        JButton btn = new JButton(text);
        btn.setPreferredSize(buttonSize);
        btn.setFocusPainted(false);
        btn.setFont(new Font("Arial", Font.BOLD, 18));
        btn.setBackground(new Color(150, 150, 150));
        btn.setForeground(Color.WHITE);
        btn.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
        return btn;
    }
    
    //delete this window and start recorded level
    public void loadRecording() {
    	this.dispose();
    	levelHandler.startRecordedLevel();
    }
    //delete this window and start level
    public void startLevel() {
    	levelHandler.startLevel();
    	this.dispose();
    }
    //delete this window and start level
    public void loadGame() {
    	this.dispose();
    	levelHandler.loadGame();
    }
    //quit the entire program
    public void exit() {LevelHandler.exit();}
}
