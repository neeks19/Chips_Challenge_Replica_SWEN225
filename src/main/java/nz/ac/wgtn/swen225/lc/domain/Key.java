package nz.ac.wgtn.swen225.lc.domain;

public class Key extends Entity{
	private String colour;
	
	Key(String colour){
		super("Key");
		this.colour = colour;
	}

	public String colour() {return colour;}
	
	public String toString() {return "Key["+colour+"]";}
}
