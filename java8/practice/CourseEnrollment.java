package practice;

import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class CourseEnrollment {

    public static void main(String[] args) {


        List<Course> courses = List.of(
                new Course("Java Basics", "Backend", 12, true),
                new Course("Spring Boot", "Backend", 20, true),
                new Course("Legacy Struts", "Backend", 15, false),
                new Course("SQL Essentials", "Database", 8, true),
                new Course("Docker & CI", "DevOps", 10, true),
                new Course("Old Jenkins", "DevOps", 6, false)
        );

        // 1. Active courses -> uppercase titles List
        System.out.println(
                courses.stream().filter(Course::isActive)
                        .map((course -> course.getTitle()
                                .toUpperCase())).toList());

        // 2. Group by track -> average hours per track
        System.out.println(courses.stream()
                .collect(Collectors.groupingBy(Course::getTrack,
                        Collectors.averagingInt(Course::getHours))));

        // 3. Partition by active -> count per group
        System.out.println(courses.stream()
                .collect(Collectors.partitioningBy(Course::isActive, Collectors.counting())));

    }
}

class Course {

    private final String track;
    private final int hours;
    private final boolean active;
    private final String title;

    public Course(String title, String track, int hours, boolean active) {
        this.title = title;
        this.track = track;
        this.hours = hours;
        this.active = active;
    }

    public String getTitle() {
        return title;
    }

    public String getTrack() {
        return track;
    }

    public boolean isActive() {
        return active;
    }

    public int getHours() {
        return hours;
    }
}
