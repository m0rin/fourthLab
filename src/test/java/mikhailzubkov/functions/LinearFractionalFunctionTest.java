package mikhailzubkov.functions;

import mikhailzubkov.exceptions.OutOfDomainException;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class LinearFractionalFunctionTest {
    private static final double DELTA = 1e-9;

    @Test
    @DisplayName("Штатная ситуация работы конструктора")
    public void linearFractionalFunctionTest() {
        LinearFractionalFunction f = new LinearFractionalFunction(1, 2, 3, 4, 0, 10);
        assertAll(
                () -> assertEquals(1.0, f.getA(), DELTA),
                () -> assertEquals(2.0, f.getB(), DELTA),
                () -> assertEquals(3.0, f.getC(), DELTA),
                () -> assertEquals(4.0, f.getD(), DELTA),
                () -> assertEquals(0.0, f.getLowerBound(), DELTA),
                () -> assertEquals(10.0, f.getUpperBound(), DELTA)
        );
    }

    @Test
    @DisplayName("Вычисление значения функции")
    public void evaluateTest() {
        LinearFractionalFunction f = new LinearFractionalFunction(1, 1, 1, -2, 3, 10);
        assertAll(
                () -> assertEquals(4.0, f.evaluate(3), DELTA),
                () -> assertEquals(2.5, f.evaluate(4), DELTA)
        );
    }

    @Test
    @DisplayName("c = 0 (и меньше EPSILON) -> исключение")
    public void zeroCTest() {
        assertAll(
                () -> assertThrows(IllegalArgumentException.class, () -> new LinearFractionalFunction(1, 1, 0, 1, 0, 1)),
                () -> assertThrows(IllegalArgumentException.class, () -> new LinearFractionalFunction(1, 1, 1e-10, 1, 0, 1))
        );
    }

    @Test
    @DisplayName("lowerBound > upperBound -> исключение")
    public void invalidBoundsTest() {
        assertThrows(IllegalArgumentException.class, () -> new LinearFractionalFunction(1, 1, 1, -2, 10, 3));
    }

    @Test
    @DisplayName("Точка разрыва внутри отрезка или на его границах -> исключение")
    public void discontinuityInsideSegmentTest() {
        assertAll(
                () -> assertThrows(IllegalArgumentException.class, () -> new LinearFractionalFunction(1, 1, 1, -2, 0, 5)),
                () -> assertThrows(IllegalArgumentException.class, () -> new LinearFractionalFunction(1, 1, 1, -2, 2, 5)),
                () -> assertThrows(IllegalArgumentException.class, () -> new LinearFractionalFunction(1, 1, 1, -2, -5, 2))
        );
    }

    @Test
    @DisplayName("Точка разрыва вне отрезка допустима")
    public void discontinuityOutsideSegmentTest() {
        assertAll(
                () -> assertDoesNotThrow(() -> new LinearFractionalFunction(1, 1, 1, -2, -5, 1)),
                () -> assertDoesNotThrow(() -> new LinearFractionalFunction(1, 1, 1, -2, 3, 10))
        );
    }

    @Test
    @DisplayName("Конструктор из двух линейных функций: область определения - пересечение")
    public void compositeConstructorTest() {
        LinearFunction numerator = new LinearFunction(1, 1, -10, 10);
        LinearFunction denominator = new LinearFunction(1, -2, 3, 20);

        LinearFractionalFunction f = new LinearFractionalFunction(numerator, denominator);

        assertAll(
                () -> assertEquals(3.0, f.getLowerBound(), DELTA),
                () -> assertEquals(10.0, f.getUpperBound(), DELTA),
                () -> assertEquals(1.0, f.getA(), DELTA),
                () -> assertEquals(1.0, f.getB(), DELTA),
                () -> assertEquals(1.0, f.getC(), DELTA),
                () -> assertEquals(-2.0, f.getD(), DELTA),
                () -> assertEquals(4.0, f.evaluate(3), DELTA)
        );
    }

    @Test
    @DisplayName("Конструктор из двух линейных функций: области не пересекаются -> исключение")
    public void compositeDisjointDomainsTest() {
        LinearFunction numerator = new LinearFunction(1, 1, 0, 1);
        LinearFunction denominator = new LinearFunction(1, -2, 5, 6);

        assertThrows(IllegalArgumentException.class,
                () -> new LinearFractionalFunction(numerator, denominator));
    }

    @Test
    @DisplayName("Конструктор из двух линейных функций: точка разрыва в области -> исключение")
    public void compositeDiscontinuityInDomainTest() {
        LinearFunction numerator = new LinearFunction(1, 1, 0, 10);
        LinearFunction denominator = new LinearFunction(1, -2, 0, 10); // полюс x = 2

        assertThrows(OutOfDomainException.class,
                () -> new LinearFractionalFunction(numerator, denominator));
    }

    @Test
    @DisplayName("Конструктор из двух линейных функций: области касаются в одной точке")
    public void compositeTouchingDomainsTest() {
        LinearFunction numerator = new LinearFunction(1, 1, 0, 5);
        LinearFunction denominator = new LinearFunction(1, -2, 5, 10);

        LinearFractionalFunction f = new LinearFractionalFunction(numerator, denominator);

        assertAll(
                () -> assertEquals(5.0, f.getLowerBound(), DELTA),
                () -> assertEquals(5.0, f.getUpperBound(), DELTA)
        );
    }
}