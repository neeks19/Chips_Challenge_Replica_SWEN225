package nz.ac.wgtn.swen225.lc.domain;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Objects;
import java.util.PriorityQueue;
import java.util.Set;

import nz.ac.wgtn.swen225.lc.domain.Tiles.Tile;

public class Enemy extends Actor{

	private final String name;
	public Enemy(int x, int y, String name) {
		super(x, y);
		this.name = name;
		// TODO Auto-generated constructor stub
	}

	@Override
	public boolean move(Direction dir, Maze m) {
		if (dir == null) {
            throw new IllegalStateException("Direction cannot be null");
        }
    	int newX = getX() + dir.dx();
    	int newY = getY() + dir.dy();
    	
    	if (newX < 0 || newX >= m.getCols()|| newY < 0 || newY >= m.getRows())
            return false;
    	
    
        Tile tile = m.getTile(newX,newY);
        
        
        
        if (!tile.isWalkable(this)) {
        	System.out.printf("Move blocked: %s at (%d,%d)%n", tile.getClass().getSimpleName(), newX, newY);
        	return false;
        }
        setPos(newX,newY);
        System.out.printf("Enemy moved to (%d,%d)%n", getX(), getY());
        tile.interact(this, m, newX, newY);
        return true;
	}
	
	public void chasePlayer(Chap chap, Maze maze) {
	    List<Node> path = findPathToPlayer(maze, chap);
	    if (path != null && path.size() > 1) {
	        Node nextStep = path.get(1); // path[0] is current position

	        // Calculate direction
	        int dx = nextStep.x - getX();
	        int dy = nextStep.y - getY();

	        Direction dir = Direction.fromDelta(dx, dy);
	        // Call your existing move method
	        move(dir, maze); // Assuming your move method takes dx, dy, maze
	    }
	}
	
	private List<Node> findPathToPlayer(Maze maze, Chap chap) {
	    int startX = getX();
	    int startY = getY();
	    int goalX = chap.getX();
	    int goalY = chap.getY();

	    PriorityQueue<Node> open = new PriorityQueue<>();
	    Set<Node> closed = new HashSet<>();

	    open.add(new Node(startX, startY, null, 0, heuristic(startX, startY, goalX, goalY)));

	    while (!open.isEmpty()) {
	        Node current = open.poll();

	        if (current.x == goalX && current.y == goalY) {
	            List<Node> path = new ArrayList<>();
	            while (current != null) {
	                path.add(current);
	                current = current.parent;
	            }
	            Collections.reverse(path);
	            return path;
	        }

	        closed.add(current);

	        for (int[] dir : new int[][] {{1,0},{-1,0},{0,1},{0,-1}}) {
	            int nx = current.x + dir[0];
	            int ny = current.y + dir[1];

	            maze.checkBounds(nx, ny);
	            if (!maze.getTile(nx, ny).isWalkable(this)) continue;

	            Node neighbor = new Node(nx, ny, current, current.g + 1, heuristic(nx, ny, goalX, goalY));
	            if (closed.contains(neighbor)) continue;

	            boolean better = true;
	            for (Node n : open) {
	                if (n.equals(neighbor) && n.f() <= neighbor.f()) {
	                    better = false;
	                    break;
	                }
	            }
	            if (better) open.add(neighbor);
	        }
	    }

	    return null; // no path found
	}

	private int heuristic(int x1, int y1, int x2, int y2) {
	    return Math.abs(x1 - x2) + Math.abs(y1 - y2);
	}

	// Node class for A*
	private static class Node implements Comparable<Node> {
	    int x, y;
	    Node parent;
	    int g, h;

	    Node(int x, int y, Node parent, int g, int h) {
	        this.x = x; this.y = y; this.parent = parent; this.g = g; this.h = h;
	    }

	    int f() { return g + h; }

	    @Override
	    public int compareTo(Node o) { return Integer.compare(this.f(), o.f()); }

	    @Override
	    public boolean equals(Object o) {
	        if (!(o instanceof Node n)) return false;
	        return this.x == n.x && this.y == n.y;
	    }

	    @Override
	    public int hashCode() { return Objects.hash(x, y); }
	}
	
	public String toString() {return "Enemy[x="+getX()+",y="+getY()+", name="+name+"]";}

}
