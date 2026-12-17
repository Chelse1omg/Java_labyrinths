package ru.dstu.labyrinths.solver;

import ru.dstu.labyrinths.model.Point;

// Алгоритм A*: эвристика - сколько шагов по прямой (только вверх/вниз/влево/вправо) до цели
public class AStarSolver extends AbstractPathFinder {

    @Override
    public String name() {
        return "astar";
    }

    @Override
    protected int heuristic(Point from, Point goal) {
        return Math.abs(from.row() - goal.row()) + Math.abs(from.col() - goal.col());
    }
}
