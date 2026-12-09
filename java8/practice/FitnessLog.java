package practice;

import java.util.*;
import java.util.stream.Collectors;

record Workout(String activity, int minutes, int calories, boolean outdoor) {
}

public class FitnessLog {
    public static void main(String[] args) {
        List<Workout> workouts = List.of(
                new Workout("Running", 40, 420, true),
                new Workout("Yoga", 60, 210, false),
                new Workout("Cycling", 75, 650, true),
                new Workout("Running", 25, 260, true),
                new Workout("Cycling", 50, 430, false),
                new Workout("Yoga", 30, 110, false)
        );

        // 1. Map<String, Integer> of activity -> total calories
        System.out.println(workouts.stream().collect(
                Collectors.groupingBy(Workout::activity,
                        Collectors.summingInt(Workout::calories))));

        // 2. Map<Boolean, List<Workout>> partitioned by outdoor
        System.out.println(workouts.stream().collect(
                Collectors.partitioningBy(Workout::outdoor, Collectors.toList())));

        // 3. List<Integer> of top 3 outdoor minutes, sorted ascending via Collections.sort(...)
        List<Workout> wrk = workouts.stream().filter(Workout::outdoor).collect(Collectors.toList());
        Collections.sort(wrk, (num1, num2) -> num2.minutes() - num1.minutes());
        wrk = wrk.stream().limit(3).collect(Collectors.toList());
        Collections.sort(wrk, (num1, num2) -> num1.minutes() - num2.minutes());
        System.out.println(wrk.stream().map(Workout::minutes).collect(Collectors.toList()));
    }
}

/*
output:
{Cycling=1080, Running=680, Yoga=320}
{false=[Workout[activity=Yoga, minutes=60, calories=210, outdoor=false], Workout[activity=Cycling, minutes=50, calories=430, outdoor=false], Workout[activity=Yoga, minutes=30, calories=110, outdoor=false]], true=[Workout[activity=Running, minutes=40, calories=420, outdoor=true], Workout[activity=Cycling, minutes=75, calories=650, outdoor=true], Workout[activity=Running, minutes=25, calories=260, outdoor=true]]}
[25, 40, 75]
 */