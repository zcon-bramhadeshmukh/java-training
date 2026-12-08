package practice;

import java.util.*;
import java.util.stream.Collectors;

//is a Java record which is a concise way to declare an immutable data carrier class
//without writing boilerplate code.

record Product(String name, String category, int price, int stock) {
}

//above code internally looks like:
/*
final class Product {
    private final String name;
    private final String category;
    private final int price;
    private final int stock;

    Product(String name, String category, int price, int stock) {
        this.name = name;
        this.category = category;
        this.price = price;
        this.stock = stock;
    }

    public String name() { return name; }
    public String category() { return category; }
    public int price() { return price; }
    public int stock() { return stock; }
    // + equals(), hashCode(), toString()
}
 */

public class InventoryManagement {

    public static void main(String[] args) {
        List<Product> products = List.of(
                new Product("Laptop", "Electronics", 900, 5),
                new Product("Mouse", "Accessories", 25, 40),
                new Product("Keyboard", "Accessories", 75, 15),
                new Product("Monitor", "Electronics", 300, 8),
                new Product("USB Hub", "Accessories", 20, 0)
        );

        // 1. Group by category -> list of product names
        System.out.println(products.stream().collect(
                Collectors.groupingBy(Product::category,
                        Collectors.mapping(Product::name, Collectors.toList()))));

        // 2. Partition by stock > 0 -> IntSummaryStatistics of price
        System.out.println(products.stream().collect(
                Collectors.partitioningBy(product -> product.stock() > 0,
                        Collectors.summarizingInt(Product::price))));

        // 3. Filter price >= 50 -> "[name1, name2, ...]"
        System.out.println(products.stream().filter(
                course -> course.price() >= 50).map(Product::name).collect(Collectors.toList()));
    }
}
