package nz.ac.wgtn.swen225.lc.domain;

import nz.ac.wgtn.swen225.lc.domain.Tiles.Tile;

public class Chap extends Actor {
    private Inventory inventory = new Inventory();
    private Game game;

    public Chap(int x, int y, Game g) {
		super(x, y);
		this.game = g;
    }

    @Override
    public void move(Direction dir) {
    	int newX = getX() + dir.dx();
    	int newY = getY() + dir.dy();
        setPos(newX,newY);

        Tile tile = game.getGameMaze().getTile(newX,newY);

        if (tile.isWalkable(this)) {
            tile.interact(this);
        }
    }

    public Inventory getInventory() {return inventory;}
    
    public Game getGame() {return game;}
    
    public void setGame(Game game) {this.game = game;}
}
