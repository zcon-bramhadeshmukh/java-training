package practice;

import java.util.*;
import java.util.stream.Collectors;

record Trip(String vehicleId, String route, double distanceKm, boolean completed) {
}


public class FleetTracker {
    public static void main(String[] args) {
        List<Trip> trips = List.of(
                new Trip("VEH-10", "North", 85.5, true),
                new Trip("VEH-12", "South", 140.0, false),
                new Trip("VEH-11", "East", 60.0, true),
                new Trip("VEH-14", "North", 110.2, false),
                new Trip("VEH-13", "South", 95.0, true),
                new Trip("VEH-15", "East", 210.5, false)
        );

        // 1. TreeSet<String> of routes for completed trips
        TreeSet<String> tree = trips.stream().filter(Trip::completed)
                .map(Trip::route)
                .collect(Collectors.toCollection(TreeSet::new));
        System.out.println(tree);

        // 2. Map<String, Double> of total distanceKm per route
        System.out.println(trips.stream().collect(
                Collectors.toMap(Trip::route, Trip::distanceKm, Double::sum)));

        // 3. List<String> of vehicleIds for top 2 longest trips, then reversed via Collections.reverse(...)
        List<String> lst = trips.stream()
                .sorted(Comparator.comparingDouble(Trip::distanceKm).reversed())
                .limit(2).map(Trip::vehicleId)
                .collect(Collectors.toList());
        Collections.reverse(lst);
        System.out.println(lst);
    }
}

/*
output:
[East, North, South]
{South=235.0, North=195.7, East=270.5}
[VEH-12, VEH-15]
 */