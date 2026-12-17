package ru.dstu.labyrinths.model;

import java.util.ArrayList;
import java.util.List;

// Лабиринт: сетка символов, старт и финиш. Здесь только данные, алгоритмов нет.
public class Maze {
    public static final char WALL = '#';
    public static final char PASSAGE = ' ';
    public static final char START = 'S';
    public static final char FINISH = 'F';
    public static final char PATH = '.';

    // Шаги: вверх, вниз, влево, вправо
    private static final int[][] MOVES = {{-1, 0}, {1, 0}, {0, -1}, {0, 1}};

    private final char[][] cells;
    private final Point start;
    private final Point finish;

    public Maze(char[][] cells, Point start, Point finish) {
        this.cells = cells;
        this.start = start;
        this.finish = finish;
    }

    public int height() {
        return cells.length;
    }

    public int width() {
        return cells[0].length;
    }

    public Point start() {
        return start;
    }

    public Point finish() {
        return finish;
    }

    public char at(Point p) {
        return cells[p.row()][p.col()];
    }

    // Соседние клетки, в которые можно пойти (не стена).
    // За границу не выйдем, потому что лабиринт обведён стенами.
    public List<Point> neighbors(Point p) {
        List<Point> result = new ArrayList<>();
        for (int[] move : MOVES) {
            Point next = new Point(p.row() + move[0], p.col() + move[1]);
            if (at(next) != WALL) {
                result.add(next);
            }
        }
        return result;
    }
}
