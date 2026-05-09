package com.tss.collections;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Test {
    public static void main(String[] args) {
//        List<Product> products=new ArrayList<>();
//        products.add(new Product(2,6,"ziscuit"));
//        products.add(new Product(0,10,"abdul"));
//        products.add(new Product(2,2,"chaman"));
//        products.add(new Product(1,1,"biscuit"));
//
//        for(Product product:products){
//            System.out.println(product);
//        }
//        Collections.sort(products,(Product o1,Product o2)->compare(o1,o2));
//
//        for(Product product:products){
//            System.out.println(product);
//        }

//        long x= Long.MAX_VALUE;
//        byte b = (byte) x;
        char c = (char) -65535;
        System.out.println((int)c);


//        Long.MAX_VALUE;
//        Float.MAX_VALUE;
//        System.out.println(b);
    }

    public static int compare(Product o1, Product o2) {
        return o1.name.compareTo(o2.name);
    }
}
