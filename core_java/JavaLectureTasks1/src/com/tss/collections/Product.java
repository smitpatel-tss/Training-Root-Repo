package com.tss.collections;

public class Product implements Comparable<Product>{
    int id;
    int numberOfProducts;
    String name;

    public Product(int id, int numberOfProducts, String name) {
        this.id = id;
        this.numberOfProducts = numberOfProducts;
        this.name = name;
    }

    @Override
    public int compareTo(Product o) {
        if(this.id>o.id)return 1;
        if(this.id<o.id)return -1;
        if(this.numberOfProducts>o.numberOfProducts)return 1;
        if(this.numberOfProducts<o.numberOfProducts)return -1;
        return 0;
    }

    @Override
    public String toString() {
        return "Product{" +
                "id=" + id +
                ", numberOfProducts=" + numberOfProducts +
                ", name='" + name + '\'' +
                '}';
    }
}
