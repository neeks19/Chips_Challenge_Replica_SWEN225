package nz.ac.wgtn.swen225.lc.app;

import java.awt.*;
import java.io.*;
import javax.swing.*;

import nz.ac.wgtn.swen225.lc.domain.Chap;
import nz.ac.wgtn.swen225.lc.domain.Game;
import nz.ac.wgtn.swen225.lc.persistence.Save;
import nz.ac.wgtn.swen225.lc.recorder.*;

public class VictoryScreen extends JFrame {
	LevelHandler levelHandler;
    Dimension buttonSize = new Dimension(200, 50);
    Game g;
    Recorder r;
    Save s = new Save();

    public VictoryScreen(Game g, Recorder r, GameScreen s) {
    	this.r = r;
    	this.g = g; 
    	setFocusable(true);
    	requestFocusInWindow();

    	//Generate application window
        setTitle("Chip's Challenge");
        setSize(800, 600);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        //Create panel 1 column 20 px apart
        JPanel panel = new JPanel(new GridLayout(0,1,0,20));

        //Add game title to panel
        JLabel title = new JLabel("VICTORY", SwingConstants.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 100));
        panel.add(title);

        //Add record button
        JButton menuBtn = createButton("Menu");
        panel.add(menuBtn);
        
        JButton saveRecBtn = createButton("Save Recording");
        panel.add(saveRecBtn);
        
        saveRecBtn.addActionListener(e -> s.getRecorder().saveRecordingToFile());
        menuBtn.addActionListener(e -> menuScreen());
        
        //Add panel to window
        add(panel, BorderLayout.CENTER);
        setVisible(true);
    }
    
    public void menuScreen() {
    	MenuScreen m = new MenuScreen();
    	this.dispose();
    }
    
    private JButton createButton(String text) {
        JButton btn = new JButton(text);
        btn.setFocusPainted(false);
        btn.setPreferredSize(new Dimension(200,100));
        btn.setFont(new Font("Arial", Font.BOLD, 18));
        btn.setBackground(new Color(150, 150, 150));
        btn.setForeground(Color.WHITE);
        btn.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
        return btn;
    }
}
