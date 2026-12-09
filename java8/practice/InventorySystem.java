package practice;

import java.util.*;
import java.util.stream.Collectors;

record Product2(String sku, String department, int stock, double price) {
}

public class InventorySystem {
    public static void main(String[] args) {
        List<Product2> products = new ArrayList<>(List.of(
                new Product2("PRD-1", "Grocery", 5, 12.5),
                new Product2("PRD-2", "Hardware", 25, 45.0),
                new Product2("PRD-3", "Stationery", 8, 5.0),
                new Product2("PRD-4", "Grocery", 15, 20.0),
                new Product2("PRD-5", "Hardware", 3, 80.0),
                new Product2("PRD-6", "Stationery", 40, 2.5)
        ));

        // 1. LinkedHashSet<String> of skus with stock < 10
        LinkedHashSet<String> lowStockSkus = products.stream()
                .filter(product -> product.stock() < 10)
                .map(Product2::sku)
                .collect(Collectors.toCollection(LinkedHashSet::new));

        System.out.println(lowStockSkus);

        // 2. Map<String, Integer> of total stock per department
        System.out.println(products.stream().collect(
                Collectors.groupingBy(Product2::department,
                        Collectors.mapping(Product2::stock,
                                Collectors.summingInt((num) -> num)))));

        // 3. List<String> of top 2 most expensive product skus, then reversed via Collections.reverse(...)

        Collections.sort(products, (
                product1, product2) -> Double.compare(product2.price(), product1.price()));
        List<String> lst = products.stream().limit(2)
                .map(Product2::sku).collect(Collectors.toList());
        Collections.reverse(lst);
        System.out.println(lst);
    }
}
/*
output:
[PRD-1, PRD-3, PRD-5]
{Grocery=20, Hardware=28, Stationery=48}
[PRD-2, PRD-5]
 */