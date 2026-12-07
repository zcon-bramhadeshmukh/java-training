package src;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import java.util.TreeSet;

public class ExCollectors {

    public static void main(String[] args) {
        List<String> list = Arrays.asList("Java", "Python", "C++", "JavaScript", "Ruby");
        //toList()
        System.out.print("Subject that starts with J: ");
        System.out.println(list.stream().filter(s -> s.startsWith("J")).collect(Collectors.toList()));

        //toSet()
        System.out.print("Subject that has y: ");
        System.out.println(list.stream().filter(s -> s.contains("y")).collect(Collectors.toSet()));

        //toMap()
        System.out.print("Subject and its length: ");
        System.out.println(list.stream().collect(Collectors.toMap(s -> s, String::length)));

        //toCollection()
        System.out.println("TreSet: " + list.stream().collect(Collectors.toCollection(() -> new TreeSet<>())));

        //counting()
        System.out.println("Count of subject: " + list.stream().collect(Collectors.counting()));

        //joining()
        System.out.println("Joining subject: " + list.stream().collect(Collectors.joining(", ")));

        //partitioningBy()
        System.out.println("Partitioning subject: " + list.stream().collect(Collectors.partitioningBy(s -> s.length() > 4)));

        //groupingBy()
        System.out.println("Grouping subject: " + list.stream().collect(Collectors.groupingBy(s -> s.length())));
        //here we can pass a second collector to groupingBy() to perform a downstream reduction on the values associated with a given key
        //for example, we can use Collectors.counting() to count the number of elements in each group, also joining, mapping,etc

        //mapping() - maps the elements with a function and then collects the results using another collector
        System.out.println("Mapping subject: " + list.stream().collect(Collectors.mapping(s -> s.toUpperCase(), Collectors.toList())));

        //reducing()
        System.out.println("Reducing subject: " + list.stream().collect(Collectors.reducing("", (s1, s2) -> s1 + s2)));

        //summarizingInt() - summarize all the int in stream with count, sum, min, average and max; similaarly fo long and double
        System.out.println("Summarizing subject: " + list.stream().collect(Collectors.summarizingInt(s -> s.length())));

        //toUnmodifiableList() - returns an unmodifiable List containing the elements of the stream
        List<String> unmodifiableList = list.stream().collect(Collectors.toUnmodifiableList());
        System.out.println("Unmodifiable List: " + unmodifiableList);
        // unmodifiableList.add("New Subject"); // this will throw UnsupportedOperationException
        //similarly using toUnmodifiableSet() and toUnmodifiableMap() will return unmodifiable Set and Map respectively

        //averagingInt() - returns the average of the int in stream; similarly for long and double
        System.out.println("Average length of subject: " + list.stream().collect(Collectors.averagingInt(String::length)));

    }
}

/*
output:
Subject that starts with J: [Java, JavaScript]
Subject that has y: [Ruby, Python]
Subject and its length: {Java=4, C++=3, JavaScript=10, Ruby=4, Python=6}
TreSet: [C++, Java, JavaScript, Python, Ruby]
Count of subject: 5
Joining subject: Java, Python, C++, JavaScript, Ruby
Partitioning subject: {false=[Java, C++, Ruby], true=[Python, JavaScript]}
Grouping subject: {3=[C++], 4=[Java, Ruby], 6=[Python], 10=[JavaScript]}
Mapping subject: [JAVA, PYTHON, C++, JAVASCRIPT, RUBY]
Reducing subject: JavaPythonC++JavaScriptRuby
Summarizing subject: IntSummaryStatistics{count=5, sum=27, min=3, average=5.400000, max=10}
Unmodifiable List: [Java, Python, C++, JavaScript, Ruby]
Average length of subject: 5.4
 */