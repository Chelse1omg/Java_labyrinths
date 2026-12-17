package ru.dstu.labyrinths;

import ru.dstu.labyrinths.exception.LabyrinthException;
import ru.dstu.labyrinths.solver.SolverRegistry;

public class Main {
    public static void main(String[] args) {
        try {
            new Application(new SolverRegistry()).run(args);
        } catch (LabyrinthException e) {
            // System.exit не вызываем, потому что тесты запускают main напрямую
            System.err.println("Ошибка: " + e.getMessage());
        }
    }
}
