package nz.ac.wgtn.swen225.lc.domain;

public class VerticalEnemy extends Actor{

	private boolean movingDown = true;
	public VerticalEnemy(int x, int y) {
		super(x, y);
	}
	

	@Override
	public void chasePlayer(Chap chap, Maze maze) {
		Direction dir = movingDown ? Direction.down : Direction.up;
        if (!move(dir, maze)) { // reverse direction if blocked
            movingDown = !movingDown;
        }
     }
	
}
