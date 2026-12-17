package ru.dstu.labyrinths.solver;

import ru.dstu.labyrinths.exception.NoPathException;
import ru.dstu.labyrinths.model.Maze;
import ru.dstu.labyrinths.model.Point;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.PriorityQueue;

// Общая часть Дейкстры и A*. Всё одинаковое, кроме эвристики:
// у Дейкстры она всегда 0, у A* это расстояние до цели.
public abstract class AbstractPathFinder implements MazeSolver {

    // Оценка расстояния от клетки до цели
    protected abstract int heuristic(Point from, Point goal);

    @Override
    public List<Point> solve(Maze maze) {
        Point start = maze.start();
        Point finish = maze.finish();

        // distance - самая короткая найденная длина пути до клетки
        Map<Point, Integer> distance = new HashMap<>();
        // parent - из какой клетки пришли (нужно, чтобы собрать путь)
        Map<Point, Point> parent = new HashMap<>();
        // очередь сама достаёт клетку с наименьшим приоритетом
        PriorityQueue<Node> queue = new PriorityQueue<>();

        distance.put(start, 0);
        queue.add(new Node(start, 0, heuristic(start, finish)));

        while (!queue.isEmpty()) {
            Node current = queue.poll();

            // Если к этой клетке уже нашли путь короче, запись устарела
            if (current.cost > distance.get(current.point)) {
                continue;
            }
            // Дошли до финиша
            if (current.point.equals(finish)) {
                return buildPath(parent, finish);
            }

            for (Point next : maze.neighbors(current.point)) {
                int newCost = current.cost + 1;
                if (newCost < distance.getOrDefault(next, Integer.MAX_VALUE)) {
                    distance.put(next, newCost);
                    parent.put(next, current.point);
                    queue.add(new Node(next, newCost, newCost + heuristic(next, finish)));
                }
            }
        }
        throw new NoPathException();
    }

    // Идём от финиша назад по parent до старта, потом разворачиваем список
    private List<Point> buildPath(Map<Point, Point> parent, Point finish) {
        List<Point> path = new ArrayList<>();
        Point current = finish;
        while (current != null) {
            path.add(current);
            current = parent.get(current);
        }
        Collections.reverse(path);
        return path;
    }

    // Клетка в очереди: сама клетка, длина пути до неё и приоритет (путь + эвристика)
    private static class Node implements Comparable<Node> {
        final Point point;
        final int cost;
        final int priority;

        Node(Point point, int cost, int priority) {
            this.point = point;
            this.cost = cost;
            this.priority = priority;
        }

        @Override
        public int compareTo(Node other) {
            return Integer.compare(priority, other.priority);
        }
    }
}
