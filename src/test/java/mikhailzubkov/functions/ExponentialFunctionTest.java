package mikhailzubkov.functions;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class ExponentialFunctionTest {
    private static final double DELTA = 1e-9;

    @Test
    @DisplayName("Штатная ситуация работы конструктора")
    public void exponentialFunctionTest() {
        ExponentialFunction f = new ExponentialFunction(2, 1, -1, 5);
        assertAll(
                () -> assertEquals(2.0, f.getA(), DELTA),
                () -> assertEquals(1.0, f.getB(), DELTA),
                () -> assertEquals(-1.0, f.getLowerBound(), DELTA),
                () -> assertEquals(5.0, f.getUpperBound(), DELTA)
        );
    }

    @Test
    @DisplayName("Вычисление значения функции")
    public void evaluateTest() {
        ExponentialFunction f = new ExponentialFunction(2, 1, -1, 5);
        assertAll(
                () -> assertEquals(3.0, f.evaluate(0), DELTA),
                () -> assertEquals(2 * Math.E + 1, f.evaluate(1), DELTA),
                () -> assertEquals(2 / Math.E + 1, f.evaluate(-1), DELTA)
        );
    }

    @Test
    @DisplayName("Отрицательный коэффициент a допустим")
    public void negativeATest() {
        ExponentialFunction f = new ExponentialFunction(-1, 0, 0, 1);
        assertEquals(-1.0, f.evaluate(0), DELTA);
    }

    @Test
    @DisplayName("a = 0 (и меньше EPSILON) -> исключение")
    public void zeroATest() {
        assertAll(
                () -> assertThrows(IllegalArgumentException.class, () -> new ExponentialFunction(0, 1, 0, 1)),
                () -> assertThrows(IllegalArgumentException.class, () -> new ExponentialFunction(1e-10, 1, 0, 1))
        );
    }

    @Test
    @DisplayName("lowerBound > upperBound -> исключение")
    public void invalidBoundsTest() {
        assertThrows(IllegalArgumentException.class, () -> new ExponentialFunction(1, 1, 5, 0));
    }

    @Test
    @DisplayName("lowerBound == upperBound допустимо")
    public void equalBoundsTest() {
        assertDoesNotThrow(() -> new ExponentialFunction(1, 0, 2, 2));
    }
}