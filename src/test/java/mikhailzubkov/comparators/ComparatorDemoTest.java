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

public class ComparatorDemoTest {
    private ProductComparator comparator;
    private Product plain;
    private WeightProduct weight;
    private PieceProduct piece;
    private PackedPieceProduct packedPiece;

    @BeforeEach
    public void setUp() {
        comparator = new ProductComparator();
        plain = new Product("Apple", "green");
        weight = new WeightProduct("Apple", "green");
        piece = new PieceProduct("Apple", "green", 0.5);
        packedPiece = new PackedPieceProduct(piece, 10, new Pack("box", 1.5));
    }

    @Test
    @DisplayName("Сортировка массива разных типов")
    public void sortMixedArrayTest() {
        Product banana = new PackedPieceProduct(new PieceProduct("Banana", "yellow", 0.2), 5, new Pack("box", 1.0));
        Product appleGreen = new PieceProduct("Apple", "green", 0.5);
        Product appleRed = new PackedWeightProduct(new WeightProduct("Apple", "red"), 2.0, new Pack("bag", 0.25));
        Product cherry = new WeightProduct("Cherry", "dark");
        Product[] array = {cherry, appleRed, banana, appleGreen};

        ComparatorDemo.sortGoods(array, comparator);

        assertArrayEquals(new Product[]{appleGreen, appleRed, banana, cherry}, array);
    }

    @Test
    @DisplayName("Сортировка в обратном порядке: comparator.reversed()")
    public void sortReversedTest() {
        Product a = new Product("Apple", "green");
        Product b = new WeightProduct("Banana", "yellow");
        Product c = new PieceProduct("Cherry", "dark", 0.1);
        Product[] array = {a, c, b};

        ComparatorDemo.sortGoods(array, comparator.reversed());

        assertArrayEquals(new Product[]{c, b, a}, array);
    }

    @Test
    @DisplayName("Сортировка устойчива: «равные» товары разных типов сохраняют порядок")
    public void sortIsStableTest() {
        Product[] array = {piece, weight, packedPiece, plain};

        ComparatorDemo.sortGoods(array, comparator);

        assertAll(
                () -> assertSame(piece, array[0]),
                () -> assertSame(weight, array[1]),
                () -> assertSame(packedPiece, array[2]),
                () -> assertSame(plain, array[3])
        );
    }

    @Test
    @DisplayName("Уже отсортированный массив и массив с дубликатами не ломаются")
    public void sortAlreadySortedAndDuplicatesTest() {
        Product a = new Product("Apple", "green");
        Product b = new Product("Banana", "yellow");
        Product[] sorted = {a, b};
        Product[] duplicates = {b, a, b, a};

        ComparatorDemo.sortGoods(sorted, comparator);
        ComparatorDemo.sortGoods(duplicates, comparator);

        assertAll(
                () -> assertArrayEquals(new Product[]{a, b}, sorted),
                () -> assertArrayEquals(new Product[]{a, a, b, b}, duplicates)
        );
    }
}
