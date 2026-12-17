package ru.dstu.labyrinths.exception;

// Лабиринт записан неверно (размер, рамка, символы, S и F)
public class InvalidMazeException extends LabyrinthException {
    public InvalidMazeException(String message) {
        super(message);
    }
}
