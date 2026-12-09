package practice;

import java.util.*;
import java.util.stream.Collectors;

record Order2(String customer, String category, double amount, boolean paid) {
}

public class Orders2 {
    public static void main(String[] args) {
        List<Order2> orders = List.of(
                new Order2("Alice", "Books", 45.0, true),
                new Order2("Bob", "Electronics", 300.0, false),
                new Order2("Alice", "Home", 120.0, true),
                new Order2("Charlie", "Books", 30.0, false),
                new Order2("Bob", "Home", 80.0, true),
                new Order2("Diana", "Electronics", 500.0, false)
        );

        // 1. Map<String, Double> of paid amount per customer
        System.out.println(orders.stream().filter(Order2::paid)
                .collect(Collectors.toMap(Order2::customer, Order2::amount,
                        Double::sum)));

        // 2. TreeSet<String> of unique customers in reverse alphabetical order
        System.out.println(orders.stream().collect(
                Collectors.mapping(Order2::customer,
                        Collectors.toCollection(() -> new TreeSet(Comparator.reverseOrder())))));

        // 3. List<Double> of unpaid order amounts, sorted descending via Collections.sort(...)
        List<Double> lst = orders.stream().filter(order -> !order.paid())
                .map(Order2::amount).collect(Collectors.toList());
        Collections.sort(lst, (amt1, amt2) -> Double.compare(amt2, amt1));
        System.out.println(lst);
    }
}
/*
output:
{Bob=80.0, Alice=165.0}
[Diana, Charlie, Bob, Alice]
[500.0, 300.0, 30.0]
 */