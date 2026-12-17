package ru.dstu.labyrinths.io;

import ru.dstu.labyrinths.exception.InvalidMazeException;
import ru.dstu.labyrinths.model.Maze;
import ru.dstu.labyrinths.model.Point;

import java.util.List;

// Превращает строки файла в Maze и проверяет формат
public class MazeParser {

    public Maze parse(List<String> lines, int height, int width) {
        if (lines.size() != height) {
            throw new InvalidMazeException(
                    "Высота лабиринта " + lines.size() + " не совпадает с заданной " + height);
        }

        char[][] cells = new char[height][];
        Point start = null;
        Point finish = null;

        for (int row = 0; row < height; row++) {
            String line = lines.get(row);
            if (line.length() != width) {
                throw new InvalidMazeException("Строка " + (row + 1) + " имеет длину "
                        + line.length() + ", ожидалась " + width);
            }
            cells[row] = line.toCharArray();

            for (int col = 0; col < width; col++) {
                char c = cells[row][col];
                String place = "(строка " + (row + 1) + ", столбец " + (col + 1) + ")";

                // Первая и последняя строки, первый и последний столбцы - только стены
                boolean onBorder = row == 0 || row == height - 1 || col == 0 || col == width - 1;
                if (onBorder && c != Maze.WALL) {
                    throw new InvalidMazeException("Лабиринт не ограничен рамкой из '#' " + place);
                }

                if (c == Maze.START) {
                    if (start != null) {
                        throw new InvalidMazeException("Найдено больше одной точки 'S'");
                    }
                    start = new Point(row, col);
                } else if (c == Maze.FINISH) {
                    if (finish != null) {
                        throw new InvalidMazeException("Найдено больше одной точки 'F'");
                    }
                    finish = new Point(row, col);
                } else if (c != Maze.WALL && c != Maze.PASSAGE) {
                    throw new InvalidMazeException("Недопустимый символ '" + c + "' " + place);
                }
            }
        }

        if (start == null) {
            throw new InvalidMazeException("В лабиринте нет стартовой точки 'S'");
        }
        if (finish == null) {
            throw new InvalidMazeException("В лабиринте нет конечной точки 'F'");
        }
        return new Maze(cells, start, finish);
    }
}
