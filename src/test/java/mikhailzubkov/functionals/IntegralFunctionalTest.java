package mikhailzubkov.functionals;

import mikhailzubkov.exceptions.OutOfDomainException;
import mikhailzubkov.functions.ExponentialFunction;
import mikhailzubkov.functions.LinearFractionalFunction;
import mikhailzubkov.functions.LinearFunction;
import mikhailzubkov.functions.SinusoidalFunction;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class IntegralFunctionalTest {
    private static final double DELTA = 1e-6;

    @Test
    @DisplayName("Линейная функция на всей области определения")
    public void linearFunctionTest() {
        // интеграл (2x + 3) от 0 до 4 = x^2 + 3x = 16 + 12 = 28
        LinearFunction f = new LinearFunction(2, 3, 0, 4);
        IntegralFunctional<LinearFunction> functional = new IntegralFunctional<>(0, 4);

        assertEquals(28.0, functional.evaluate(f), DELTA);
    }

    @Test
    @DisplayName("Пределы интегрирования внутри области определения")
    public void subIntervalTest() {
        // интеграл (2x + 3) от 1 до 3 = (9 + 9) - (1 + 3) = 14
        LinearFunction f = new LinearFunction(2, 3, 0, 4);
        IntegralFunctional<LinearFunction> functional = new IntegralFunctional<>(1, 3);

        assertEquals(14.0, functional.evaluate(f), DELTA);
    }

    @Test
    @DisplayName("Пределы в обратном порядке меняют знак результата")
    public void reversedLimitsTest() {
        LinearFunction f = new LinearFunction(2, 3, 0, 4);
        IntegralFunctional<LinearFunction> functional = new IntegralFunctional<>(4, 0);

        assertEquals(-28.0, functional.evaluate(f), DELTA);
    }

    @Test
    @DisplayName("Нулевой интервал интегрирования даёт 0")
    public void zeroLengthIntervalTest() {
        LinearFunction f = new LinearFunction(2, 3, 0, 4);
        IntegralFunctional<LinearFunction> functional = new IntegralFunctional<>(2, 2);

        assertEquals(0.0, functional.evaluate(f), DELTA);
    }

    @Test
    @DisplayName("Синусоидальная функция: интеграл sin(x) от 0 до pi равен 2")
    public void sinusoidalFunctionTest() {
        SinusoidalFunction f = new SinusoidalFunction(1, 1, 0, Math.PI);
        IntegralFunctional<SinusoidalFunction> functional = new IntegralFunctional<>(0, Math.PI);

        assertEquals(2.0, functional.evaluate(f), DELTA);
    }

    @Test
    @DisplayName("Экспоненциальная функция: интеграл e^x от 0 до 1 равен e - 1")
    public void exponentialFunctionTest() {
        ExponentialFunction f = new ExponentialFunction(1, 0, 0, 1);
        IntegralFunctional<ExponentialFunction> functional = new IntegralFunctional<>(0, 1);

        assertEquals(Math.E - 1, functional.evaluate(f), DELTA);
    }

    @Test
    @DisplayName("Пределы интегрирования шире области определения -> OutOfDomainException")
    public void limitsOutOfDomainTest() {
        LinearFunction f = new LinearFunction(2, 3, 0, 4);

        assertAll(
                () -> assertThrows(OutOfDomainException.class,
                        () -> new IntegralFunctional<LinearFunction>(-1, 4).evaluate(f)),
                () -> assertThrows(OutOfDomainException.class,
                        () -> new IntegralFunctional<LinearFunction>(0, 5).evaluate(f)),
                () -> assertThrows(OutOfDomainException.class,
                        () -> new IntegralFunctional<LinearFunction>(5, -1).evaluate(f))
        );
    }

    @Test
    @DisplayName("Дробно-линейная функция на всей области определения")
    public void linearFractionalFunctionTest() {
        // (x + 1) / (x - 2) = 1 + 3 / (x - 2); первообразная x + 3 * ln(x - 2)
        // от 3 до 5: (5 + 3 ln 3) - 3 = 2 + 3 ln 3
        LinearFractionalFunction f = new LinearFractionalFunction(1, 1, 1, -2, 3, 5);
        IntegralFunctional<LinearFractionalFunction> functional = new IntegralFunctional<>(3, 5);

        assertEquals(2 + 3 * Math.log(3), functional.evaluate(f), DELTA);
    }

    @Test
    @DisplayName("Дробно-линейная функция: пределы внутри области определения")
    public void linearFractionalFunctionSubIntervalTest() {
        // от 4 до 5: (5 + 3 ln 3) - (4 + 3 ln 2) = 1 + 3 ln 3 - 3 ln 2
        LinearFractionalFunction f = new LinearFractionalFunction(1, 1, 1, -2, 3, 5);
        IntegralFunctional<LinearFractionalFunction> functional = new IntegralFunctional<>(4, 5);

        assertEquals(1 + 3 * Math.log(3) - 3 * Math.log(2), functional.evaluate(f), DELTA);
    }

    @Test
    @DisplayName("Дробно-линейная функция: пределы в обратном порядке меняют знак")
    public void linearFractionalFunctionReversedLimitsTest() {
        LinearFractionalFunction f = new LinearFractionalFunction(1, 1, 1, -2, 3, 5);
        IntegralFunctional<LinearFractionalFunction> functional = new IntegralFunctional<>(5, 3);

        assertEquals(-(2 + 3 * Math.log(3)), functional.evaluate(f), DELTA);
    }
}