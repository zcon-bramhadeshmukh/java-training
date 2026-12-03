import java.util.ArrayList;
import java.util.HashMap;

public class ForEach {

    public static void main(String[] args) {
        ArrayList<String> list = new ArrayList<>();
        list.add("Java");
        list.add("Python");
        list.add("C++");

        //lambda expression
        list.forEach(item -> System.out.print(item + " "));
        System.out.println();

        //method reference
        list.forEach(System.out::println);

        HashMap<String, Integer> map = new HashMap<>();
        map.put("Java", 1);
        map.put("Python", 2);
        map.put("C++", 3);

        //lambda expression
        map.forEach((key, value) -> System.out.println(key + " : " + value));

        //method reference
        // map.forEach(System.out::println);//can't do this because map has two parameters and println has only one parameter
    }
}
