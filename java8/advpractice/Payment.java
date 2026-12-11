package advpractice;

import java.util.*;
import java.util.stream.Collectors;

record Order(
        String orderId,
        String customer,
        String product,
        String category,
        int quantity,
        double unitPrice,
        String status,
        String paymentMethod
) {
}

public class Payment {
    public static void main(String[] args) {

        List<Order> orders = List.of(
                new Order("O101", "Alice", "Laptop", "Electronics", 1, 65000, "COMPLETED", "CARD"),
                new Order("O102", "Bob", "Mouse", "Electronics", 3, 800, "DELIVERED", "UPI"),
                new Order("O103", "Alice", "Keyboard", "Electronics", 2, 2500, "COMPLETED", "CARD"),
                new Order("O104", "Charlie", "Chair", "Furniture", 2, 4500, "DELIVERED", "NET_BANKING"),
                new Order("O105", "Bob", "Desk", "Furniture", 1, 12000, "CANCELLED", "UPI"),
                new Order("O106", "David", "Phone", "Electronics", 1, 30000, "COMPLETED", "UPI"),
                new Order("O107", "Alice", "Monitor", "Electronics", 2, 15000, "DELIVERED", "CARD"),
                new Order("O108", "Charlie", "Sofa", "Furniture", 1, 25000, "COMPLETED", "NET_BANKING"),
                new Order("O109", "David", "Table", "Furniture", 2, 7000, "PROCESSING", "CARD"),
                new Order("O110", "Bob", "Mouse", "Electronics", 2, 800, "DELIVERED", "UPI"),
                new Order("O111", "Alice", "Chair", "Furniture", 1, 4500, "PROCESSING", "CARD"),
                new Order("O112", "Charlie", "Keyboard", "Electronics", 3, 2500, "DELIVERED", "UPI"),
                new Order("O113", "David", "Laptop", "Electronics", 1, 65000, "CANCELLED", "CARD"),
                new Order("O114", "Bob", "Sofa", "Furniture", 1, 25000, "COMPLETED", "NET_BANKING"),
                new Order("O115", "Charlie", "Monitor", "Electronics", 1, 15000, "DELIVERED", "CARD")
        );

        // Customer Purchase Summary (Map<String, Double>)
        //- Consider orders with status = "COMPLETED" or "DELIVERED".
        //- Group orders by customer.
        //- Calculate the total revenue per customer (quantity * unitPrice).
        //- Exclude customers whose total revenue is below 5000.
        //- Sort by revenue descending, then customer name ascending.
        //- Collect into a LinkedHashMap
        Map<String, Double> map = orders.stream().filter(
                        (order) -> Objects.equals(order.status(), "COMPLETED")
                                || Objects.equals(order.status(), "DELIVERED"))
                .collect(Collectors.groupingBy(Order::customer,
                        Collectors.summingDouble(ord -> (int) (ord.quantity() * ord.unitPrice()))))
                .entrySet().stream().filter(
                        (ord -> ord.getValue() >= 5000))
                .sorted(Map.Entry.<String, Double>comparingByValue().reversed().thenComparing(
                        Map.Entry.<String, Double>comparingByKey()))
                .collect(Collectors.toMap(Map.Entry::getKey, Map.Entry::getValue, Double::sum,
                        LinkedHashMap::new));
        System.out.println(map);

        // Product Performance Analysis (Map<String, Set<String>>)
        //- Consider orders with quantity >= 2 and status != "CANCELLED".
        //- Group by category.
        //- Collect unique product names for each category.
        //- Sort product names alphabetically.
        //- Store each product collection as a TreeSet.
        //- Store the outer map as a TreeMap.

        Map<String, Set<String>> map2 = orders.stream()
                .filter(ord -> ord.quantity() >= 2 && !Objects.equals(ord.status(), "CANCELLED"))
                .collect(Collectors.groupingBy(Order::category,
                        TreeMap::new,
                        Collectors.mapping(Order::product,
                                Collectors.toCollection(TreeSet::new))));
        System.out.println(map2);

        // Customer Order Classification (Map<Boolean, Map<String, Long>>)
        //- Consider orders with status != "CANCELLED".
        //- Partition orders based on whether quantity * unitPrice >= 10000.
        //- Within each partition, group by paymentMethod.
        //- Count the number of orders for each payment method.
        //- Collect the inner maps as LinkedHashMap.
        Map<Boolean, Map<String, Long>> map3 = orders.stream()
                .filter(ord -> !Objects.equals(ord.status(), "CANCELLED"))
                .collect(Collectors.partitioningBy(ord -> ord.quantity() * ord.unitPrice() >= 10000,
                        Collectors.groupingBy(Order::paymentMethod,
                                LinkedHashMap::new,
                                Collectors.counting())));
        System.out.println(map3);

        //Customer Category Spending (Map<String, Map<String, Double>>)
        //- Consider orders where status is "COMPLETED" or "DELIVERED".
        //- Group by customer, then by category.
        //- Calculate total spending per category for each customer (quantity * unitPrice).
        //- Use TreeMap for the outer map and LinkedHashMap for inner maps.
        //- Exclude category entries where total spending is below 5000.
        Map<String, Map<String, Double>> map4 = orders.stream()
                .filter(ord -> Objects.equals(ord.status(), "COMPLETED")
                        || Objects.equals(ord.status(), "DELIVERED"))
                .collect(Collectors.groupingBy(Order::customer,
                        TreeMap::new,
                        Collectors.collectingAndThen(
                                Collectors.groupingBy(Order::category,
                                        LinkedHashMap::new,
                                        Collectors.summingDouble(ord -> (double) (ord.unitPrice() * ord.quantity()))),
                                cat -> cat.entrySet().stream()
                                        .filter(ord -> ord.getValue() >= 5000)
                                        .collect(Collectors.toMap(Map.Entry::getKey, Map.Entry::getValue,
                                                Double::sum, LinkedHashMap::new)))));
        System.out.println(map4);

        // Product Sales Ranking (LinkedHashMap<String, Long>)
        //- Consider orders where status is not "CANCELLED".
        //- Group by product and calculate total units sold.
        //- Exclude products with fewer than 2 units sold.
        //- Sort by total units sold descending.
        //- If units are equal, sort alphabetically by product name.
        //- Collect into a LinkedHashMap.
        Map<String, Long> map5 = orders.stream()
                .filter(od -> !Objects.equals(od.status(), "CANCELLED"))
                .collect(Collectors.collectingAndThen(
                        Collectors.groupingBy(Order::product,
                                Collectors.summingLong(Order::quantity)
                        ), ord -> ord.entrySet().stream()
                                .filter(o -> o.getValue() >= 2)
                                .sorted(Map.Entry.<String, Long>comparingByValue().reversed()
                                        .thenComparing(Map.Entry.<String, Long>comparingByKey()))))
                .collect(Collectors.toMap(Map.Entry::getKey, Map.Entry::getValue,
                        Long::sum, LinkedHashMap::new));
        System.out.println(map5);

        // Payment Method Revenue Classification (Map<String, List<String>>)
        //- Consider orders where status is "COMPLETED" or "DELIVERED".
        //- Group by payment method.
        //- Collect unique customer names for each payment method.
        //- Sort customer names alphabetically.
        //- Keep only payment methods having at least 2 unique customers.
        //- Use TreeMap for the outer map and ArrayList for the customer collections.
        Map<String, List<String>> map6 = orders.stream()
                .filter(ord -> Objects.equals(ord.status(), "DELIVERED")
                        || Objects.equals(ord.status(), "COMPLETED"))
                .collect(Collectors.groupingBy(
                        Order::paymentMethod,
                        TreeMap::new,
                        Collectors.mapping(
                                Order::customer,
                                Collectors.collectingAndThen(
                                        Collectors.toCollection(TreeSet::new),
                                        ArrayList::new
                                )
                        )
                ))
                .entrySet().stream()
                .filter(entry -> entry.getValue().size() >= 2)
                .collect(Collectors.toMap(
                        Map.Entry::getKey,
                        Map.Entry::getValue,
                        (a, b) -> a,
                        TreeMap::new
                ));

        System.out.println(map6);

    }
}

/*
output:
{Alice=100000.0, Charlie=56500.0, David=30000.0, Bob=29000.0}
{Electronics=[Keyboard, Monitor, Mouse], Furniture=[Chair, Table]}
{false={UPI=3, CARD=2, NET_BANKING=1}, true={CARD=4, UPI=1, NET_BANKING=2}}
{Alice={Electronics=100000.0}, Bob={Furniture=25000.0}, Charlie={Furniture=34000.0, Electronics=22500.0}, David={Electronics=30000.0}}
{Keyboard=5, Mouse=5, Chair=3, Monitor=3, Sofa=2, Table=2}
{CARD=[Alice, Charlie], NET_BANKING=[Bob, Charlie], UPI=[Bob, Charlie, David]}
 */