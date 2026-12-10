package mikhailzubkov.functions;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class SinusoidalFunctionTest {
    private static final double DELTA = 1e-9;

    @Test
    @DisplayName("Штатная ситуация работы конструктора")
    public void sinusoidalFunctionTest() {
        SinusoidalFunction f = new SinusoidalFunction(2, 3, -10, 10);
        assertAll(
                () -> assertEquals(2.0, f.getA(), DELTA),
                () -> assertEquals(3.0, f.getB(), DELTA),
                () -> assertEquals(-10.0, f.getLowerBound(), DELTA),
                () -> assertEquals(10.0, f.getUpperBound(), DELTA)
        );
    }

    @Test
    @DisplayName("Вычисление значения функции")
    public void evaluateTest() {
        SinusoidalFunction f = new SinusoidalFunction(2, 3, -10, 10);
        assertAll(
                () -> assertEquals(0.0, f.evaluate(0), DELTA),
                () -> assertEquals(2.0, f.evaluate(Math.PI / 6), DELTA),
                () -> assertEquals(-2.0, f.evaluate(Math.PI / 2), DELTA)
        );
    }

    @Test
    @DisplayName("Отрицательные a и b допустимы")
    public void negativeParametersTest() {
        SinusoidalFunction f = new SinusoidalFunction(-2, -3, -10, 10);
        assertEquals(2.0, f.evaluate(Math.PI / 6), DELTA);
    }

    @Test
    @DisplayName("a = 0 или b = 0 (и меньше EPSILON) -> исключение")
    public void zeroParametersTest() {
        assertAll(
                () -> assertThrows(IllegalArgumentException.class, () -> new SinusoidalFunction(0, 1, 0, 1)),
                () -> assertThrows(IllegalArgumentException.class, () -> new SinusoidalFunction(1, 0, 0, 1)),
                () -> assertThrows(IllegalArgumentException.class, () -> new SinusoidalFunction(1e-10, 1, 0, 1)),
                () -> assertThrows(IllegalArgumentException.class, () -> new SinusoidalFunction(1, 1e-10, 0, 1))
        );
    }

    @Test
    @DisplayName("lowerBound > upperBound -> исключение")
    public void invalidBoundsTest() {
        assertThrows(IllegalArgumentException.class, () -> new SinusoidalFunction(1, 1, 5, 0));
    }

    @Test
    @DisplayName("lowerBound == upperBound допустимо")
    public void equalBoundsTest() {
        assertDoesNotThrow(() -> new SinusoidalFunction(1, 1, 2, 2));
    }
}