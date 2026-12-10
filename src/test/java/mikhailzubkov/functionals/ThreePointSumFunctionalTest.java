package mikhailzubkov.functionals;

import mikhailzubkov.functions.ExponentialFunction;
import mikhailzubkov.functions.LinearFractionalFunction;
import mikhailzubkov.functions.LinearFunction;
import mikhailzubkov.functions.SinusoidalFunction;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class ThreePointSumFunctionalTest {
    private static final double DELTA = 1e-9;

    @Test
    @DisplayName("Линейная функция: f(a) + f(b) + f((a+b)/2)")
    public void linearFunctionTest() {
        // f(x) = 2x + 3 на [0, 4]: f(0) = 3, f(4) = 11, f(2) = 7
        LinearFunction f = new LinearFunction(2, 3, 0, 4);
        ThreePointSumFunctional<LinearFunction> functional = new ThreePointSumFunctional<>();

        assertEquals(21.0, functional.evaluate(f), DELTA);
    }

    @Test
    @DisplayName("Синусоидальная функция")
    public void sinusoidalFunctionTest() {
        // sin(0) + sin(pi) + sin(pi/2) = 1
        SinusoidalFunction f = new SinusoidalFunction(1, 1, 0, Math.PI);
        ThreePointSumFunctional<SinusoidalFunction> functional = new ThreePointSumFunctional<>();

        assertEquals(1.0, functional.evaluate(f), DELTA);
    }

    @Test
    @DisplayName("Дробно-линейная функция, точка разрыва справа от отрезка")
    public void linearFractionalFunctionTest() {
        // f(x) = (x + 1) / (x - 2) на [3, 5]: f(3) = 4, f(5) = 2, f(4) = 2.5
        LinearFractionalFunction f = new LinearFractionalFunction(1, 1, 1, -2, 3, 5);
        ThreePointSumFunctional<LinearFractionalFunction> functional = new ThreePointSumFunctional<>();

        assertEquals(8.5, functional.evaluate(f), DELTA);
    }

    @Test
    @DisplayName("Дробно-линейная функция, точка разрыва слева от отрезка")
    public void linearFractionalFunctionNegativeBoundsTest() {
        // f(x) = (x + 1) / (x - 2) на [-5, 1]: f(-5) = 4/7, f(1) = -2, f(-2) = 0.25
        LinearFractionalFunction f = new LinearFractionalFunction(1, 1, 1, -2, -5, 1);
        ThreePointSumFunctional<LinearFractionalFunction> functional = new ThreePointSumFunctional<>();

        assertEquals(4.0 / 7 - 2 + 0.25, functional.evaluate(f), DELTA);
    }

    @Test
    @DisplayName("Экспоненциальная функция")
    public void exponentialFunctionTest() {
        // e^0 + e^2 + e^1
        ExponentialFunction f = new ExponentialFunction(1, 0, 0, 2);
        ThreePointSumFunctional<ExponentialFunction> functional = new ThreePointSumFunctional<>();

        assertEquals(1 + Math.exp(2) + Math.E, functional.evaluate(f), DELTA);
    }

    @Test
    @DisplayName("Совпадающие границы: три одинаковые точки")
    public void equalBoundsTest() {
        LinearFunction f = new LinearFunction(1, 0, 2, 2);
        ThreePointSumFunctional<LinearFunction> functional = new ThreePointSumFunctional<>();

        assertEquals(6.0, functional.evaluate(f), DELTA);
    }

    @Test
    @DisplayName("Отрицательные границы")
    public void negativeBoundsTest() {
        // f(x) = x на [-4, 0]: -4 + 0 + (-2) = -6
        LinearFunction f = new LinearFunction(1, 0, -4, 0);
        ThreePointSumFunctional<LinearFunction> functional = new ThreePointSumFunctional<>();

        assertEquals(-6.0, functional.evaluate(f), DELTA);
    }
}