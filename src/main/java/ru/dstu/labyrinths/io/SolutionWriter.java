package ru.dstu.labyrinths.io;

import ru.dstu.labyrinths.exception.LabyrinthException;
import ru.dstu.labyrinths.model.Maze;
import ru.dstu.labyrinths.model.Point;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

// Записывает файл с результатом
public class SolutionWriter {

    // Создаёт пустой файл. Нужен, чтобы при ошибке остался пустой файл.
    public void createEmpty(Path file) {
        writeText(file, "");
    }

    // Записывает лабиринт, где путь отмечен точками. S и F остаются на месте.
    public void write(Path file, Maze maze, List<Point> path) {
        Set<Point> pathCells = new HashSet<>(path);
        StringBuilder text = new StringBuilder();

        for (int row = 0; row < maze.height(); row++) {
            for (int col = 0; col < maze.width(); col++) {
                Point p = new Point(row, col);
                char c = maze.at(p);
                if (c == Maze.PASSAGE && pathCells.contains(p)) {
                    c = Maze.PATH;
                }
                text.append(c);
            }
            text.append('\n');
        }
        writeText(file, text.toString());
    }

    private void writeText(Path file, String text) {
        try {
            Files.writeString(file, text);
        } catch (IOException e) {
            throw new LabyrinthException("Не удалось записать файл '" + file + "': " + e.getMessage(), e);
        }
    }
}
