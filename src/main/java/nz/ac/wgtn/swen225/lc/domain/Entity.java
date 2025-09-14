package nz.ac.wgtn.swen225.lc.domain;

public abstract class Entity {
	private final String type;
	
	Entity(String type){
		this.type = type;
	}
	
	public String type() {return type;}
}
