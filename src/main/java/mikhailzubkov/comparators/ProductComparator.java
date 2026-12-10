package mikhailzubkov.comparators;

import mikhailzubkov.products.Product;

import java.util.Comparator;

public class ProductComparator implements Comparator<Product> {
    @Override
    public int compare(Product o1, Product o2) {
        int compareFlag = o1.getName().compareTo(o2.getName());
        if (compareFlag == 0) {
            compareFlag = o1.getDescription().compareTo(o2.getDescription());
        }
        return compareFlag;
    }
}
