import java.util.ArrayList;
import java.util.stream.Stream;

public class ExParallelStream {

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

        //filtering even numbers from the list using parallel stream
        System.out.println("Even numbers:");
        Stream<Integer> stream = list.parallelStream().filter(i -> i%2 == 0);
        stream.forEach(System.out::println);
        //forEach() is a terminal operation that takes a Consumer and applies it to each element of the stream
        //in this case it prints each even number to the console.

        //mapping the to their squares
        System.out.print("Squares of numbers: ");
        Stream<Integer> stream2 = list.parallelStream().map(i -> i*i);
        System.out.print(stream2.toList()+"\n");  

        //reducing the numbers to their sum
        int sum = list.parallelStream().reduce(0, (a,b) -> a+b);
        System.out.println("Sum: " + sum);

        //count()
        long count = list.parallelStream().count();
        System.out.println("Count: " + count);

        //distinct()
        long distinctCount = list.parallelStream().distinct().count();
        System.out.println("Distinct Count: " + distinctCount);

        //sorted()
        System.out.print("Sorted numbers: ");
        Stream<Integer> stream3 = list.parallelStream().sorted();
        System.out.print(stream3.toList()+"\n");

        //limit()
        System.out.print("First 3 numbers: ");
        Stream<Integer> stream4 = list.parallelStream().limit(3);
        System.out.print(stream4.toList()+"\n");

        //skip()
        System.out.print("Numbers after skipping first 3: ");
        Stream<Integer> stream5 = list.parallelStream().skip(3);
        System.out.print(stream5.toList()+"\n");
        
        //min() and max()
        Integer min = list.parallelStream().min(Integer::compare).orElse(null);
        Integer max = list.parallelStream().max(Integer::compare).orElse(null);
        System.out.println("Min: " + min);
        System.out.println("Max: " + max);

        //reduce() with identity and accumulator
        int product = list.parallelStream().reduce(1, (a,b) -> a*b);
        System.out.println("Product: " + product);

        //iterate() and limit() 
        System.out.print("First 10 even numbers which are not divisible by 5: ");
        Stream<Integer> stream6 = Stream.iterate(2, n -> n + 2).filter(i->i%5!=0).limit(10);
        System.out.print(stream6.toList()+"\n");

        // short circuiting operations
        //anyMatch()
        boolean anyMatch = list.parallelStream().anyMatch(i -> i > 5);
        System.out.println("Any number greater than 5: " + anyMatch);

        //allMatch()
        boolean allMatch = list.parallelStream().allMatch(i -> i > 0);
        System.out.println("All numbers greater than 0: " + allMatch);

        //noneMatch()
        boolean noneMatch = list.parallelStream().noneMatch(i -> i < 0);
        System.out.println("No numbers less than 0: " + noneMatch);

        //findFirst()
        Integer first = list.parallelStream().findFirst().orElse(null);
        System.out.println("First number: " + first);

        //findAny()
        Integer any = list.parallelStream().findAny().orElse(null);
        System.out.println("Any number: " + any);

        //stream and parallerStream share the same methods but parallelStream() allows for parallel processing of the stream elements, 
        //which can improve performance for large datasets, also both implements the same Stream interface 
        //and can be used interchangeably in most cases.

    }
}

/*
output:
Original list: [1, 2, 1, 2, 4, 3, 6, 5]
Even numbers:
4
6
2
2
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
Any number greater than 5: true
All numbers greater than 0: true
No numbers less than 0: true
First number: 1
Any number: 3
 */