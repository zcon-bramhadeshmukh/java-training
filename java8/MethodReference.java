import java.util.function.BiFunction;
import java.util.function.Function;

interface MyInterface {
    void myMethod(String name);
}

class MyClass {
    MyClass(String name) {
        System.out.println("constructor called");
    }
    public void myMethod(String name) {
        System.out.println("Hello " + name);
    }
}

public class MethodReference {

    public static void main(String[] args) {

        Function<String, Integer> function = Integer::parseInt;//method reference to static method of Integer class
        //Function<R,T> where R is the return type and T is the argument type, mainly used to convert datatypes
        //here we are using method reference to implement a functional interface "Function"
        //Function interface has a method apply which takes an argument of type T and returns a value of type R
        System.out.println(function.apply("123"));

        //BiFunction is a functional interface that takes two arguments and returns a value
        BiFunction<Integer, Integer, Integer> biFunction = Integer::sum; //method reference to static method of Integer class
        //BiFunction<T,U,R> where T and U are the argument types and R is the return type
        //mainly used to perform operations on two arguments
        //here we are using method reference to implement a functional interface "BiFunction"
        System.out.println(biFunction.apply(10, 20));

        //method reference to instance method of a class
        MyClass myClass = new MyClass("Bramha");
        MyInterface myInterface = myClass::myMethod;
        myInterface.myMethod("Bramha");

        //method reference to constructor
        MyInterface myInterface2 = MyClass::new;
        myInterface2.myMethod("Bramha");
        
    }
}
