package nz.ac.wgtn.swen225.lc.domain;

public class HorizontalEnemy extends Actor{

	private boolean movingRight = true;
	
	public HorizontalEnemy(int x, int y) {
		super(x, y);
	}

	@Override
	public void chasePlayer(Chap chap, Maze maze) {
		Direction dir = movingRight ? Direction.right : Direction.left;
        if (!move(dir, maze)) { // reverse direction if blocked
            movingRight = !movingRight;
        }
	}
}
