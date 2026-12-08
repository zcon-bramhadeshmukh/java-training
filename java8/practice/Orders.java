package practice;

import java.util.*;
import java.util.stream.Collectors;

record Order(String id, String customer, int amount, boolean paid) {
}

public class Orders {
    public static void main(String[] args) {
        List<Order> orders = List.of(
                new Order("ORD-1", "Alice", 150, true),
                new Order("ORD-2", "Bob", 40, false),
                new Order("ORD-3", "Alice", 220, true),
                new Order("ORD-4", "Charlie", 90, true),
                new Order("ORD-5", "Bob", 120, false)
        );

        // 1. Total amount of paid orders
        System.out.println(orders.stream().filter(Order::paid).mapToInt(Order::amount).sum());

        // 2. Group by customer -> sum of amount
        System.out.println(orders.stream().collect(
                Collectors.groupingBy(Order::customer, Collectors.summingInt(Order::amount))));

        // 3. Partition by amount >= 100 -> Set of order IDs
        System.out.println(orders.stream().collect(Collectors.partitioningBy(order -> order.amount() >= 100,
                Collectors.mapping(Order::id, Collectors.toCollection(HashSet::new)))));
    }

}
