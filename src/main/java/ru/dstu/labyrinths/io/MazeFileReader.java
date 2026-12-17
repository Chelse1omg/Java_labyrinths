package ru.dstu.labyrinths.io;

import ru.dstu.labyrinths.exception.LabyrinthException;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

// Читает файл лабиринта по строкам
public class MazeFileReader {

    public List<String> read(Path file) {
        try {
            return Files.readAllLines(file);
        } catch (IOException e) {
            throw new LabyrinthException("Не удалось прочитать файл '" + file + "': " + e.getMessage(), e);
        }
    }
}
