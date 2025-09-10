package nz.ac.wgtn.swen225.lc.app;

import java.awt.*;
import javax.swing.*;

public class MenuScreen extends JFrame {
    Dimension buttonSize = new Dimension(200, 50);

    public MenuScreen() {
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
        setPreferredSize(buttonSize);
        panel.add(startBtn);

        //Add load game button to panel
        JButton loadBtn = new JButton("Load Game");
        setPreferredSize(buttonSize);
        panel.add(loadBtn);
        
        //Add quit button
        JButton quit = new JButton("Quit");
        setPreferredSize(buttonSize);
        panel.add(quit);
        
        //Add panel to window
        add(panel, BorderLayout.CENTER);
        setVisible(true);
    }
}
