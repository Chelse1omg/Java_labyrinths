package ru.dstu.labyrinths;

import ru.dstu.labyrinths.cli.CliArguments;
import ru.dstu.labyrinths.cli.CliParser;
import ru.dstu.labyrinths.io.MazeFileReader;
import ru.dstu.labyrinths.io.MazeParser;
import ru.dstu.labyrinths.io.SolutionWriter;
import ru.dstu.labyrinths.model.Maze;
import ru.dstu.labyrinths.model.Point;
import ru.dstu.labyrinths.solver.MazeSolver;
import ru.dstu.labyrinths.solver.SolverRegistry;

import java.util.List;

// Порядок работы программы: аргументы -> чтение -> алгоритм -> запись
public class Application {

    private final SolverRegistry registry;
    private final CliParser cliParser = new CliParser();
    private final MazeFileReader reader = new MazeFileReader();
    private final MazeParser mazeParser = new MazeParser();
    private final SolutionWriter writer = new SolutionWriter();

    public Application(SolverRegistry registry) {
        this.registry = registry;
    }

    public void run(String[] args) {
        if (args.length == 0) {
            printAlgorithms();
            return;
        }

        CliArguments cli = cliParser.parse(args);

        // Аргументы верные, поэтому файл создаём сразу.
        // Если дальше будет ошибка, он останется пустым.
        writer.createEmpty(cli.output());

        MazeSolver solver = registry.get(cli.algorithm());
        Maze maze = mazeParser.parse(reader.read(cli.input()), cli.height(), cli.width());
        List<Point> path = solver.solve(maze);
        writer.write(cli.output(), maze, path);
    }

    private void printAlgorithms() {
        System.out.println("Available solvers:");
        for (String name : registry.names()) {
            System.out.println("- " + name);
        }
    }
}
