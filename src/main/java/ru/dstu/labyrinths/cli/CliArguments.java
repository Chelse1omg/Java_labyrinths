package ru.dstu.labyrinths.cli;

import java.nio.file.Path;

// Аргументы командной строки: алгоритм, входной и выходной файлы, высота и ширина
public record CliArguments(String algorithm, Path input, Path output, int height, int width) {
}
