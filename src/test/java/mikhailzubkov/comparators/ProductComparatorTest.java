package mikhailzubkov.comparators;

import mikhailzubkov.products.Pack;
import mikhailzubkov.products.Product;
import mikhailzubkov.products.piece.PackedPieceProduct;
import mikhailzubkov.products.piece.PieceProduct;
import mikhailzubkov.products.weight.PackedWeightProduct;
import mikhailzubkov.products.weight.WeightProduct;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class ProductComparatorTest {
    private ProductComparator comparator;
    private Product plain;
    private WeightProduct weight;
    private PieceProduct piece;
    private PackedPieceProduct packedPiece;
    private PackedWeightProduct packedWeight;

    @BeforeEach
    public void setUp() {
        comparator = new ProductComparator();
        plain = new Product("Apple", "green");
        weight = new WeightProduct("Apple", "green");
        piece = new PieceProduct("Apple", "green", 0.5);
        packedPiece = new PackedPieceProduct(piece, 10, new Pack("box", 1.5));
        packedWeight = new PackedWeightProduct(weight, 2.0, new Pack("bag", 0.25));
    }

    @Test
    @DisplayName("Сравнение по названию")
    public void compareByNameTest() {
        Product apple = new Product("Apple", "x");
        Product banana = new Product("Banana", "x");

        assertAll(
                () -> assertTrue(comparator.compare(apple, banana) < 0),
                () -> assertTrue(comparator.compare(banana, apple) > 0)
        );
    }

    @Test
    @DisplayName("Названия равны: сравнение по описанию")
    public void compareByDescriptionTest() {
        Product green = new Product("Apple", "green");
        Product red = new Product("Apple", "red");

        assertAll(
                () -> assertTrue(comparator.compare(green, red) < 0),
                () -> assertTrue(comparator.compare(red, green) > 0)
        );
    }

    @Test
    @DisplayName("Название важнее описания")
    public void nameHasPriorityTest() {
        Product first = new Product("Apple", "zzz");
        Product second = new Product("Banana", "aaa");

        assertTrue(comparator.compare(first, second) < 0);
    }

    @Test
    @DisplayName("Одинаковые название и описание: 0")
    public void equalProductsTest() {
        assertEquals(0, comparator.compare(new Product("Apple", "green"), new Product("Apple", "green")));
    }

    @Test
    @DisplayName("Регистр учитывается: заглавные буквы идут раньше строчных")
    public void caseSensitiveTest() {
        Product upper = new Product("Apple", "x");
        Product lower = new Product("apple", "x");

        assertAll(
                () -> assertTrue(comparator.compare(upper, lower) < 0),
                () -> assertTrue(comparator.compare(lower, upper) > 0)
        );
    }

    @Test
    @DisplayName("Префикс идёт раньше более длинной строки; пустая строка раньше любой")
    public void prefixAndEmptyStringTest() {
        assertAll(
                () -> assertTrue(comparator.compare(new Product("App", "x"), new Product("Apple", "x")) < 0),
                () -> assertTrue(comparator.compare(new Product("", "x"), new Product("A", "x")) < 0),
                () -> assertTrue(comparator.compare(new Product("A", ""), new Product("A", "x")) < 0)
        );
    }

    @Test
    @DisplayName("Тип продукта не влияет: все наследники с одинаковыми полями равны")
    public void allSubclassesEqualByComparatorTest() {
        Product[] all = {plain, weight, piece, packedPiece, packedWeight};

        for (Product a : all) {
            for (Product b : all) {
                assertEquals(0, comparator.compare(a, b));
            }
        }
    }

    @Test
    @DisplayName("Наследники разных типов сравниваются по названию")
    public void subclassesByNameTest() {
        WeightProduct flour = new WeightProduct("Flour", "wheat");
        PieceProduct apple = new PieceProduct("Apple", "green", 0.5);
        PackedPieceProduct bananas = new PackedPieceProduct(
                new PieceProduct("Banana", "yellow", 0.2), 5, new Pack("box", 1.0));
        PackedWeightProduct sugar = new PackedWeightProduct(
                new WeightProduct("Sugar", "white"), 1.0, new Pack("bag", 0.1));

        assertAll(
                () -> assertTrue(comparator.compare(apple, bananas) < 0),
                () -> assertTrue(comparator.compare(bananas, flour) < 0),
                () -> assertTrue(comparator.compare(flour, sugar) < 0),
                () -> assertTrue(comparator.compare(sugar, apple) > 0)
        );
    }

    @Test
    @DisplayName("Наследники с одинаковым названием сравниваются по описанию")
    public void subclassesByDescriptionTest() {
        PieceProduct green = new PieceProduct("Apple", "green", 0.5);
        PackedWeightProduct red = new PackedWeightProduct(
                new WeightProduct("Apple", "red"), 2.0, new Pack("bag", 0.25));

        assertAll(
                () -> assertTrue(comparator.compare(green, red) < 0),
                () -> assertTrue(comparator.compare(red, green) > 0)
        );
    }

    @Test
    @DisplayName("Упаковка, количество и масса не влияют на сравнение")
    public void extraFieldsIgnoredTest() {
        PackedPieceProduct small = new PackedPieceProduct(piece, 1, new Pack("bag", 0.1));
        PackedPieceProduct big = new PackedPieceProduct(piece, 1000, new Pack("crate", 50));
        PieceProduct heavy = new PieceProduct("Apple", "green", 100);

        assertAll(
                () -> assertEquals(0, comparator.compare(small, big)),
                () -> assertEquals(0, comparator.compare(small, heavy)),
                () -> assertEquals(0, comparator.compare(big, piece))
        );
    }

    @Test
    @DisplayName("Компаратор считает равными товары, для которых equals даёт false")
    public void inconsistentWithEqualsTest() {
        assertAll(
                () -> assertNotEquals(weight, piece),
                () -> assertNotEquals(piece, packedPiece),
                () -> assertEquals(0, comparator.compare(weight, piece)),
                () -> assertEquals(0, comparator.compare(piece, packedPiece))
        );
    }

    @Test
    @DisplayName("Рефлексивность: compare(x, x) == 0")
    public void reflexivityTest() {
        Product[] all = {plain, weight, piece, packedPiece, packedWeight};
        for (Product p : all) {
            assertEquals(0, comparator.compare(p, p));
        }
    }

    @Test
    @DisplayName("Антисимметричность: знак compare(x, y) противоположен знаку compare(y, x)")
    public void antisymmetryTest() {
        Product[] all = {
                plain, piece, packedWeight,
                new WeightProduct("Banana", "yellow"),
                new PieceProduct("Apple", "red", 0.3),
                new Product("apple", "green"),
                new Product("", "")
        };

        for (Product a : all) {
            for (Product b : all) {
                assertEquals(Integer.signum(comparator.compare(a, b)),
                        -Integer.signum(comparator.compare(b, a)));
            }
        }
    }

    @Test
    @DisplayName("Транзитивность: из a < b и b < c следует a < c")
    public void transitivityTest() {
        Product a = new Product("Apple", "green");
        Product b = new PieceProduct("Apple", "red", 0.5);
        Product c = new WeightProduct("Banana", "yellow");

        assertAll(
                () -> assertTrue(comparator.compare(a, b) < 0),
                () -> assertTrue(comparator.compare(b, c) < 0),
                () -> assertTrue(comparator.compare(a, c) < 0)
        );
    }

    @Test
    @DisplayName("Название null -> NullPointerException")
    public void nullNameTest() {
        Product nullName = new Product(null, "x");
        Product normal = new Product("Apple", "x");

        assertAll(
                () -> assertThrows(NullPointerException.class, () -> comparator.compare(nullName, normal)),
                () -> assertThrows(NullPointerException.class, () -> comparator.compare(normal, nullName))
        );
    }

    @Test
    @DisplayName("Описание null при равных названиях -> NullPointerException")
    public void nullDescriptionTest() {
        Product nullDescription = new Product("Apple", null);
        Product normal = new Product("Apple", "x");

        assertAll(
                () -> assertThrows(NullPointerException.class, () -> comparator.compare(nullDescription, normal)),
                () -> assertThrows(NullPointerException.class, () -> comparator.compare(normal, nullDescription))
        );
    }

    @Test
    @DisplayName("Описание null не мешает, если названия разные")
    public void nullDescriptionWithDifferentNamesTest() {
        Product nullDescription = new Product("Apple", null);
        Product normal = new Product("Banana", "x");

        assertTrue(comparator.compare(nullDescription, normal) < 0);
    }
}