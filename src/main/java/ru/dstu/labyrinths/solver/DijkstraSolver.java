package ru.dstu.labyrinths.solver;

import ru.dstu.labyrinths.model.Point;

// Алгоритм Дейкстры: эвристика всегда 0
public class DijkstraSolver extends AbstractPathFinder {

    @Override
    public String name() {
        return "dijkstra";
    }

    @Override
    protected int heuristic(Point from, Point goal) {
        return 0;
    }
}
