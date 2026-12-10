package practice;

import java.util.*;
import java.util.stream.Collectors;

record Flight(String code, String airline, double fare, int delayMinutes, boolean cancelled) {
}

public class FlightReport {

    public static void main(String[] args) {
        List<Flight> flights = List.of(
                new Flight("FL-201", "IndiGo", 5400.0, 25, false),
                new Flight("FL-202", "Air India", 8200.0, 90, false),
                new Flight("FL-203", "Vistara", 7100.0, 0, true),
                new Flight("FL-204", "IndiGo", 4900.0, 60, false),
                new Flight("FL-205", "Air India", 9500.0, 15, true),
                new Flight("FL-206", "Vistara", 6800.0, 45, false)
        );

        // 1. Reverse-sorted TreeSet<String> of airlines for non-cancelled flights
        System.out.println(flights.stream().filter((flight) -> !flight.cancelled())
                .map(Flight::airline)
                .collect(Collectors.toCollection(() -> new TreeSet(Comparator.reverseOrder()))));

        // 2. Map<String, Double> of average fare per airline
        System.out.println(flights.stream()
                .collect(Collectors.groupingBy(Flight::airline,
                        Collectors.averagingDouble(Flight::fare))));

        // 3. List<String> of codes for top 2 most delayed non-cancelled flights, then reversed via Collections.reverse(...)
        ArrayList<String> top = flights.stream()
                .filter((flight -> !flight.cancelled()))
                .sorted(Comparator.comparingInt(Flight::delayMinutes).reversed())
                .limit(2)
                .map(Flight::code)
                .collect(Collectors.toCollection(ArrayList::new));
        Collections.reverse(top);
        System.out.println(top);
    }
}

/*
output:
[Vistara, IndiGo, Air India]
{Vistara=6950.0, Air India=8850.0, IndiGo=5150.0}
[FL-204, FL-202]
 */
