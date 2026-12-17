package ru.dstu.labyrinths.exception;

// Неверные аргументы командной строки
public class InvalidArgumentsException extends LabyrinthException {
    public InvalidArgumentsException(String message) {
        super(message);
    }
}
