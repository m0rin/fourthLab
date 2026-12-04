package mikhailzubkov.comparators;

import java.util.Arrays;
import java.util.Comparator;

public class ComparatorDemo {
    public static <T> void sortGoods(T[] array, Comparator<? super T> comparator) {
        Arrays.sort(array, comparator);
    }
}
