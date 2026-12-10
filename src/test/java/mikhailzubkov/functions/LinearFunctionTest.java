package mikhailzubkov.functions;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class LinearFunctionTest {
    private static final double DELTA = 1e-9;

    @Test
    @DisplayName("Штатная ситуация работы конструктора")
    public void linearFunctionTest() {
        LinearFunction f = new LinearFunction(2, 3, -1, 5);
        assertAll(
                () -> assertEquals(2.0, f.getA(), DELTA),
                () -> assertEquals(3.0, f.getB(), DELTA),
                () -> assertEquals(-1.0, f.getLowerBound(), DELTA),
                () -> assertEquals(5.0, f.getUpperBound(), DELTA)
        );
    }

    @Test
    @DisplayName("Вычисление значения функции")
    public void evaluateTest() {
        LinearFunction f = new LinearFunction(2, 3, -1, 5);
        assertAll(
                () -> assertEquals(3.0, f.evaluate(0), DELTA),
                () -> assertEquals(5.0, f.evaluate(1), DELTA),
                () -> assertEquals(1.0, f.evaluate(-1), DELTA)
        );
    }

    @Test
    @DisplayName("Отрицательный коэффициент a допустим")
    public void negativeATest() {
        LinearFunction f = new LinearFunction(-2, 1, 0, 10);
        assertEquals(-3.0, f.evaluate(2), DELTA);
    }

    @Test
    @DisplayName("a = 0 (и меньше EPSILON) -> исключение")
    public void zeroATest() {
        assertAll(
                () -> assertThrows(IllegalArgumentException.class, () -> new LinearFunction(0, 1, 0, 1)),
                () -> assertThrows(IllegalArgumentException.class, () -> new LinearFunction(1e-10, 1, 0, 1))
        );
    }

    @Test
    @DisplayName("lowerBound > upperBound -> исключение")
    public void invalidBoundsTest() {
        assertThrows(IllegalArgumentException.class, () -> new LinearFunction(1, 1, 5, 0));
    }

    @Test
    @DisplayName("lowerBound == upperBound допустимо")
    public void equalBoundsTest() {
        assertDoesNotThrow(() -> new LinearFunction(1, 1, 2, 2));
    }
}