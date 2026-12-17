package ru.dstu.labyrinths.solver;

import ru.dstu.labyrinths.exception.InvalidArgumentsException;

import java.util.ArrayList;
import java.util.List;

// Список всех алгоритмов. Чтобы добавить новый, нужно создать класс
// и добавить его в конструктор ниже. Остальной код менять не надо.
public class SolverRegistry {

    private final List<MazeSolver> solvers = new ArrayList<>();

    public SolverRegistry() {
        solvers.add(new DijkstraSolver());
        solvers.add(new AStarSolver());
    }

    public List<String> names() {
        List<String> names = new ArrayList<>();
        for (MazeSolver solver : solvers) {
            names.add(solver.name());
        }
        return names;
    }

    public MazeSolver get(String name) {
        for (MazeSolver solver : solvers) {
            if (solver.name().equalsIgnoreCase(name)) {
                return solver;
            }
        }
        throw new InvalidArgumentsException(
                "Неизвестный алгоритм '" + name + "'. Доступные: " + String.join(", ", names()));
    }
}
