package nz.ac.wgtn.swen225.lc.app;

import java.awt.Color;
import java.awt.Font;
import java.awt.Image;
import java.awt.image.BufferedImage;
import java.util.Map;

import javax.swing.ImageIcon;
import javax.swing.JLabel;
import javax.swing.JPanel;

import nz.ac.wgtn.swen225.lc.domain.*;
import nz.ac.wgtn.swen225.lc.renderer.SpriteLoader;

public class InventoryDisplay {
	
	 public void updateInventory(JPanel inventory, Game g) {
	        //clear everything from inventory
	        for (int i = 0; i < inventory.getComponentCount(); i++) {
	            JLabel square = (JLabel) inventory.getComponent(i);
	            square.setIcon(null);
	            square.setText("");
	        }

	        int index = 0;
	        
	        //keys
	        Map<Colour,Integer> keys = g.getChap().getInventory().getKeys();
	        for (Map.Entry<Colour, Integer> key: keys.entrySet()) {
	        	
	            if (index >= inventory.getComponentCount()) break;

	            Colour c = key.getKey();
	            int count = key.getValue();
	            //load in and scale the keys to fit in the border
	            BufferedImage img = SpriteLoader.getSprite(c.name().toLowerCase() + "_key");
	            Image scaled = img.getScaledInstance(35, 35, Image.SCALE_SMOOTH);
	            //add image to the border square
	            JLabel square = (JLabel) inventory.getComponent(index);
	            square.setIcon(new ImageIcon(scaled));
	            
	            //if theres more than one key, print out how many there are
	            if (count > 1) {
	                square.setText("x" + count);
	                square.setHorizontalTextPosition(JLabel.CENTER);
	                square.setVerticalTextPosition(JLabel.BOTTOM);
	                square.setForeground(Color.BLACK);
	                square.setFont(new Font("Arial", Font.BOLD, 12));
	            }

	            index++;
	        }

	        //add treasure to the inventory
	        int treasure = g.getChap().getInventory().collectedChipCount();
	        
	        if (treasure > 0 && index < inventory.getComponentCount()) {
	        	//add the image and scale it to fit in the border
	            BufferedImage img = SpriteLoader.getSprite("treasure");
	            Image scaled = img.getScaledInstance(35, 35, Image.SCALE_SMOOTH);
	            //add the image to the inventory border
	            JLabel square = (JLabel) inventory.getComponent(index);
	            square.setIcon(new ImageIcon(scaled));

	            //if theres more than one treasure, print out how many there are
	            if (treasure > 1) {
	                square.setText("x" + treasure);
	                square.setHorizontalTextPosition(JLabel.CENTER);
	                square.setVerticalTextPosition(JLabel.BOTTOM);
	                square.setForeground(Color.BLACK);
	                square.setFont(new Font("Arial", Font.BOLD, 12));
	            }
	        }
	    }
	    

}
