package ru.dstu.labyrinths.cli;

import ru.dstu.labyrinths.exception.InvalidArgumentsException;

import java.nio.file.InvalidPathException;
import java.nio.file.Path;

// Разбирает аргументы: <algorithm> <input_file> <output_file> <height> <width>
public class CliParser {

    public static final String USAGE = "Использование: <algorithm> <input_file> <output_file> <height> <width>";

    public CliArguments parse(String[] args) {
        if (args.length != 5) {
            throw new InvalidArgumentsException(
                    "Ожидалось 5 аргументов, получено " + args.length + ". " + USAGE);
        }
        try {
            return new CliArguments(
                    args[0],
                    Path.of(args[1]),
                    Path.of(args[2]),
                    parsePositive(args[3], "height"),
                    parsePositive(args[4], "width"));
        } catch (InvalidPathException e) {
            throw new InvalidArgumentsException("Некорректный путь к файлу: " + e.getInput());
        }
    }

    // Превращает текст в положительное целое число или бросает понятную ошибку
    private int parsePositive(String text, String name) {
        int value;
        try {
            value = Integer.parseInt(text);
        } catch (NumberFormatException e) {
            throw new InvalidArgumentsException(name + " должно быть целым числом: " + text);
        }
        if (value <= 0) {
            throw new InvalidArgumentsException(name + " должно быть положительным числом: " + text);
        }
        return value;
    }
}
