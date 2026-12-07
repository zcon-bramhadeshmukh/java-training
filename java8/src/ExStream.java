package src;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Stream;

public class ExStream {

    public static void main(String[] args) {
        ArrayList<Integer> list = new ArrayList<>();
        list.add(1);
        list.add(2);
        list.add(1);
        list.add(2);
        list.add(4);
        list.add(3);
        list.add(6);
        list.add(5);
        System.out.println("Original list: " + list);

        //filtering even numbers from the list using stream
        System.out.println("Even numbers:");
        Stream<Integer> stream = list.stream().filter(i -> i % 2 == 0);
        stream.forEach(System.out::println);
        //forEach() is a terminal operation that takes a Consumer and applies it to each element of the stream
        //in this case it prints each even number to the console.

        //mapping the to their squares
        System.out.print("Squares of numbers: ");
        Stream<Integer> stream2 = list.stream().map(i -> i * i);
        System.out.print(stream2.toList() + "\n");

        //reducing the numbers to their sum
        int sum = list.stream().reduce(0, (a, b) -> a + b);
        System.out.println("Sum: " + sum);

        //count()
        long count = list.stream().count();
        System.out.println("Count: " + count);

        //distinct()
        long distinctCount = list.stream().distinct().count();
        System.out.println("Distinct Count: " + distinctCount);

        //sorted()
        System.out.print("Sorted numbers: ");
        Stream<Integer> stream3 = list.stream().sorted();
        System.out.print(stream3.toList() + "\n");

        //limit()
        System.out.print("First 3 numbers: ");
        Stream<Integer> stream4 = list.stream().limit(3);
        System.out.print(stream4.toList() + "\n");

        //skip()
        System.out.print("Numbers after skipping first 3: ");
        Stream<Integer> stream5 = list.stream().skip(3);
        System.out.print(stream5.toList() + "\n");

        //min() and max()
        Integer min = list.stream().min(Integer::compare).orElse(null);
        Integer max = list.stream().max(Integer::compare).orElse(null);
        System.out.println("Min: " + min);
        System.out.println("Max: " + max);

        //reduce() with identity and accumulator
        int product = list.stream().reduce(1, (a, b) -> a * b);
        System.out.println("Product: " + product);

        //iterate() and limit() 
        System.out.print("First 10 even numbers which are not divisible by 5: ");
        Stream<Integer> stream6 = Stream.iterate(2, n -> n + 2).filter(i -> i % 5 != 0).limit(10);
        System.out.print(stream6.toList() + "\n");

        //flatMap() - used to flatten a stream of streams into a single stream
        List<Integer> listOfLists = list.stream().flatMap(i -> Stream.of(i, i * 10)).toList();
        System.out.println("Flattened list: " + listOfLists);
        //here it will multiply each number by 10 and create a new stream of the original number and its multiple
        //then flatten it into a single stream

        //flatMapToInt() - used to flatten a stream of streams into a single stream of primitive int values
        int sumOfSquares = list.stream().flatMapToInt(i -> Stream.of(i * i).mapToInt(Integer::intValue)).sum();
        System.out.println("Sum of squares: " + sumOfSquares);
        //here it will square each number and create a new stream of the squared values
        //then flatten it into a single stream of primitive int values and sum them up
        //similary we can do for flatMapToDouble() and flatMapToLong() to flatten a stream of streams into a single stream of primitive double and long values respectively

        //peek() - used to perform an action on each element of the stream without consuming it
        System.out.print("Peeked numbers: ");
        System.out.println(list.stream().peek(i -> System.out.print(i + " ")).filter(i -> i / 2 == 2).toList());

        //generate() - used to generate an infinite stream of random numbers
        System.out.print("Random numbers: ");
        Stream<Double> randomNumbers = Stream.generate(Math::random);
        randomNumbers.limit(5).forEach(System.out::print);

        //of() - used to create a stream from a fixed set of values
        System.out.println("\nStream of fixed values: " + Stream.of(1, 2, 3, 4, 5).toList());

        //empty() - used to create an empty stream
        System.out.println("Empty stream: " + Stream.empty().toList());

        //cancat() - used to concatenate two streams
        System.out.println("Concatenated stream: " + Stream.concat(Stream.of(1, 2, 3, 3, 4), Stream.of(5, 6, 7, 8)).toList());

        // short circuiting operations
        //anyMatch()
        boolean anyMatch = list.stream().anyMatch(i -> i > 5);
        System.out.println("Any number greater than 5: " + anyMatch);

        //allMatch()
        boolean allMatch = list.stream().allMatch(i -> i > 0);
        System.out.println("All numbers greater than 0: " + allMatch);

        //noneMatch()
        boolean noneMatch = list.stream().noneMatch(i -> i < 0);
        System.out.println("No numbers less than 0: " + noneMatch);

        //findFirst()
        Integer first = list.stream().findFirst().orElse(null);
        System.out.println("First number: " + first);

        //findAny()
        Integer any = list.stream().findAny().orElse(null);
        System.out.println("Any number: " + any);

        List<Integer> result = Stream.of(10, 20, 30)
                .filter(x -> x > 15)
                .map(x -> x * 2)
                .limit(1)
                .toList();
        System.out.println(result);
    }
}


/*
output:
Original list: [1, 2, 1, 2, 4, 3, 6, 5]
Even numbers:
2
2
4
6
Squares of numbers: [1, 4, 1, 4, 16, 9, 36, 25]
Sum: 24
Count: 8
Distinct Count: 6
Sorted numbers: [1, 1, 2, 2, 3, 4, 5, 6]
First 3 numbers: [1, 2, 1]
Numbers after skipping first 3: [2, 4, 3, 6, 5]
Min: 1
Max: 6
Product: 1440
First 10 even numbers which are not divisible by 5: [2, 4, 6, 8, 12, 14, 16, 18, 22, 24]
Flattened list: [1, 10, 2, 20, 1, 10, 2, 20, 4, 40, 3, 30, 6, 60, 5, 50]
Sum of squares: 96
Peeked numbers: 1 2 1 2 4 3 6 5 [4, 5]
Random numbers: 0.31365692834077820.63882139977639570.55967222579684020.64142158470353060.0702870904248527
Stream of fixed values: [1, 2, 3, 4, 5]
Empty stream: []
Concatenated stream: [1, 2, 3, 3, 4, 5, 6, 7, 8]
Any number greater than 5: true
All numbers greater than 0: true
No numbers less than 0: true
First number: 1
Any number: 1
 */
