package com.tss.collections;

import java.util.Comparator;

public class sortWithName implements Comparator<Product> {
    @Override
    public int compare(Product o1, Product o2) {
        return o1.name.compareTo(o2.name);
    }
}
