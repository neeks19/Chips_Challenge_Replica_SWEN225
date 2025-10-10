package nz.ac.wgtn.swen225.lc.domain;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Objects;
import java.util.PriorityQueue;
import java.util.Set;

/**
 * Enemy actor that uses A* algorithm to follow player in game maze.
 * @author geigermate@myvuw.ac.nz Mate Geiger Student ID:300659902
 */
public class Enemy extends Actor {

  private Maze maze;

  /**
   * Generate enemy actor.
   *
   * @param x    specific x position in maze
   * @param y    specific y position in maze
   * @param maze Enemy maze
   */
  public Enemy(int x, int y, Maze maze) {
    super(x, y);
    maze.checkBounds(x, y);
    this.maze = maze;
  }

  /**
   * Implements A* algorithm to follow/chase player in maze.
   *
   * @param chap Player actor to target
   * @param maze Specific game maze
   */
  @Override
  public void chasePlayer(Chap chap, Maze maze) {
    List<Node> path = findPathToPlayer(maze, chap);
    if (path != null && path.size() > 1) {
      Node nextStep = path.get(1);

      int dx = nextStep.x - getX();
      int dy = nextStep.y - getY();

      Direction dir = Direction.fromDelta(dx, dy);
      move(dir, maze);
    }
  }

  // A* algorithm for enemy behavior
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

      for (int[] dir : new int[][] { { 1, 0 }, { -1, 0 }, { 0, 1 }, { 0, -1 } }) {
        int nx = current.x + dir[0];
        int ny = current.y + dir[1];

        if (nx < 0 || ny < 0 || nx >= maze.getCols() || ny >= maze.getRows())
          continue;

        maze.checkBounds(nx, ny);
        if (!maze.getTile(nx, ny).isWalkable(this))
          continue;

        Node neighbor = new Node(nx, ny, current, current.g + 1, heuristic(nx, ny, goalX, goalY));
        if (closed.contains(neighbor))
          continue;

        boolean better = true;
        for (Node n : open) {
          if (n.equals(neighbor) && n.f() <= neighbor.f()) {
            better = false;
            break;
          }
        }
        if (better)
          open.add(neighbor);
      }
    }

    return null; // no path found
  }

  private int heuristic(int x1, int y1, int x2, int y2) {
    return Math.abs(x1 - x2) + Math.abs(y1 - y2);
  }

  // Node class for A*
  private static record Node(int x, int y, Node parent, int g, int h) implements Comparable<Node> {
    int f() {
      return g + h;
    }

    @Override
    public int compareTo(Node o) {
      return Integer.compare(this.f(), o.f());
    }

    @Override
    public boolean equals(Object o) {
      if (!(o instanceof Node n))
        return false;
      return this.x == n.x && this.y == n.y;
    }

    @Override
    public int hashCode() {
      return Objects.hash(x, y);
    }
  }

  /**
   * Enemy toString.
   */
  public String toString() {
    return "Enemy[x=" + getX() + ",y=" + getY() + "]";
  }

}
