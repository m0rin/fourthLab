package mikhailzubkov.quadratic_equation;

import mikhailzubkov.QuadraticEquation;
import mikhailzubkov.exceptions.NoSolutionException;
import mikhailzubkov.quadratic_equation.QuadraticEquationMaxer;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;

import static org.junit.jupiter.api.Assertions.*;

public class QuadraticEquationMaxerTest {
    private static QuadraticEquation[] quadraticEquations;
    private final static double DELTA = 1e-9;

    @BeforeAll
    static void init() {
        quadraticEquations = new QuadraticEquation[6];
        quadraticEquations[0] = new QuadraticEquation(1.0, 0.0, 0.0);
        quadraticEquations[1] = new QuadraticEquation(1.0, 1.0, 0.0);
        quadraticEquations[2] = new QuadraticEquation(1.0, 0.0, 1.0);
        quadraticEquations[3] = new QuadraticEquation(1.0, 1.0, 1.0);
        quadraticEquations[4] = new QuadraticEquation(1.0, 2.0, 1.0);
        quadraticEquations[5] = new QuadraticEquation(1.0, 1.0, -2.0);
    }

    @Test
    @DisplayName("Один корень")
    void getMaxRootOneRootTest() {
        assertAll(
                () -> assertEquals(0.0, new QuadraticEquationMaxer(quadraticEquations[0]).getMaxRoot(), DELTA),
                () -> assertEquals(-1.0, new QuadraticEquationMaxer(quadraticEquations[4]).getMaxRoot(), DELTA)
        );
    }

    @Test
    @DisplayName("Два корня")
    void getMaxRootTwoRootTest() {
        assertAll(
                () -> assertEquals(0.0, new QuadraticEquationMaxer(quadraticEquations[1]).getMaxRoot(), DELTA),
                () -> assertEquals(1.0, new QuadraticEquationMaxer(quadraticEquations[5]).getMaxRoot(), DELTA)
        );
    }

    @Test
    @DisplayName("Нет корней, проброс исключения")
    void getMaxRootNoneRootTest() {
        assertAll(
                () -> assertThrows(NoSolutionException.class, () -> new QuadraticEquationMaxer(quadraticEquations[2]).getMaxRoot()),
                () -> assertThrows(NoSolutionException.class, () -> new QuadraticEquationMaxer(quadraticEquations[3]).getMaxRoot())
        );
    }
}
