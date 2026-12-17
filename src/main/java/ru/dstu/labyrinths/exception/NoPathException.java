package ru.dstu.labyrinths.exception;

// Пути от S до F нет
public class NoPathException extends LabyrinthException {
    public NoPathException() {
        super("Путь от 'S' до 'F' не существует");
    }
}
