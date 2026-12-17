package ru.dstu.labyrinths.solver;

import ru.dstu.labyrinths.model.Maze;
import ru.dstu.labyrinths.model.Point;

import java.util.List;

// Любой алгоритм поиска пути реализует этот интерфейс
public interface MazeSolver {

    // Название алгоритма в командной строке, например "astar"
    String name();

    // Возвращает клетки пути от S до F. Если пути нет, бросает NoPathException
    List<Point> solve(Maze maze);
}
