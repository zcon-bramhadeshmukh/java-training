package practice;

import java.util.*;
import java.util.stream.Collectors;

record Shipment(String shipmentId, String hub, List<String> itemCodes, double weightKg, boolean delayed) {
}


public class WareHouse {
    public static void main(String[] args) {
        List<Shipment> shipments = List.of(
                new Shipment("SHP-501", "Mumbai", List.of("ITM-A", "ITM-B"), 120.5, true),
                new Shipment("SHP-502", "Delhi", List.of("ITM-B", "ITM-C"), 85.0, false),
                new Shipment("SHP-503", "Mumbai", List.of("ITM-D"), 210.0, false),
                new Shipment("SHP-504", "Bengaluru", List.of("ITM-A", "ITM-E"), 95.5, true),
                new Shipment("SHP-505", "Delhi", List.of("ITM-C", "ITM-F"), 175.0, true),
                new Shipment("SHP-506", "Bengaluru", List.of("ITM-E", "ITM-G"), 60.0, false)
        );

        // 1. TreeSet<String> of unique itemCodes from delayed shipments
        TreeSet tree = shipments.stream().filter(Shipment::delayed)
                .flatMap(shipment -> shipment.itemCodes().stream())
                .collect(Collectors.toCollection(TreeSet::new));
        System.out.println(tree);

        // 2. Map<String, Double> of average weightKg per hub
        System.out.println(shipments.stream().collect(
                Collectors.groupingBy(Shipment::hub,
                        Collectors.mapping(Shipment::weightKg,
                                Collectors.averagingDouble(Double::doubleValue)))));

        // 3. List<String> of top 2 hubs by total weightKg descending, then reversed via Collections.reverse(...)
        Map<String, Double> map = shipments.stream()
                .collect(Collectors.groupingBy(
                        Shipment::hub,
                        Collectors.summingDouble(Shipment::weightKg)
                ));

        List<String> lst = map.entrySet().stream()
                .sorted(Map.Entry.<String, Double>comparingByValue().reversed())
                .limit(2)
                .map(Map.Entry::getKey)
                .collect(Collectors.toCollection(ArrayList::new));

        Collections.reverse(lst);
        System.out.println(lst);
    }
}

/*
output:
[ITM-A, ITM-B, ITM-C, ITM-E, ITM-F]
{Delhi=130.0, Bengaluru=77.75, Mumbai=165.25}
[Delhi, Mumbai]
 */