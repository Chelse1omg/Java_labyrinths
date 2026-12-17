package ru.dstu.labyrinths.exception;

// Общее исключение программы. Его текст показываем пользователю.
public class LabyrinthException extends RuntimeException {
    public LabyrinthException(String message) {
        super(message);
    }

    public LabyrinthException(String message, Throwable cause) {
        super(message, cause);
    }
}
