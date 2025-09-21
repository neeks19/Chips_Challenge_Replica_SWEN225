package nz.ac.wgtn.swen225.lc.domain;

public class Key extends Entity{
	private Colour colour;
	
	public Key(Colour colour){
		super("Key");
		this.colour = colour;
	}

	public Colour getColour() {return colour;}
	
	public String toString() {return "Key["+colour+"]";}
}
