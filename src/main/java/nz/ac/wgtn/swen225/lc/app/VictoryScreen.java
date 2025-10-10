package nz.ac.wgtn.swen225.lc.app;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GridLayout;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;
import nz.ac.wgtn.swen225.lc.domain.Game;
import nz.ac.wgtn.swen225.lc.persistence.Save;
import nz.ac.wgtn.swen225.lc.recorder.Recorder;

/**
 * Represents the victory screen displayed when the player wins a level.
 * 
 * @author Tomuri Keane, Student ID: 300662230
 */
public class VictoryScreen extends JFrame {

  /** Handles level transitions. */
  private LevelHandler levelHandler;

  /** Standard button size. */
  private final Dimension buttonSize = new Dimension(200, 50);


  /**
   * Constructs a new victory screen.
   *
   * @param g the game instance
   * @param r the recorder instance
   * @param screen the game screen
   */
  public VictoryScreen(Game g, Recorder r, GameScreen screen) {
    setFocusable(true);
    requestFocusInWindow();

    setTitle("Chip's Challenge");
    setSize(800, 600);
    setDefaultCloseOperation(EXIT_ON_CLOSE);

    JPanel panel = new JPanel(new GridLayout(0, 1, 0, 20));

    JLabel title = new JLabel("VICTORY", SwingConstants.CENTER);
    title.setFont(new Font("Arial", Font.BOLD, 100));
    panel.add(title);

    JButton menuBtn = createButton("Menu");
    JButton saveRecBtn = createButton("Save Recording");

    panel.add(menuBtn);
    panel.add(saveRecBtn);

    saveRecBtn.addActionListener(e -> screen.getRecorder().saveRecordingToFile());
    menuBtn.addActionListener(e -> menuScreen());
    setLocationRelativeTo(null);
    add(panel, BorderLayout.CENTER);
    setVisible(true);
  }

  /** Opens the menu screen and disposes of the current window. */
  private void menuScreen() {
    new MenuScreen();
    dispose();
  }

  /**
   * Creates a styled button with consistent formatting.
   *
   * @param text the button label
   * @return the styled JButton
   */
  private JButton createButton(String text) {
	    JButton btn = new JButton(text);
	    btn.setPreferredSize(buttonSize);
	    btn.setFocusPainted(false);
	    btn.setFont(new Font("Arial", Font.BOLD, 50));
	    btn.setBackground(new Color(250, 250, 0));
	    btn.setForeground(Color.BLACK);
	    btn.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
	    return btn;
	  }

}
