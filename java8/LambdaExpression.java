import java.util.ArrayList;

interface MyInterface {
    void myMethod(String name);
}

interface Addition {
    int add(int a, int b);
}

public class LambdaExpression {
    public static void main(String[] args) {
        
        //labda with no parameter
        Runnable r1 = () -> {
            System.out.println("Hello World");
        };
        r1.run();
        //here we are using lambda expression to implement a functional interface Runnable

        
        //lambda with parameter
        MyInterface mi = (name) -> {
            System.out.println("Hello " + name);
        };

        String name = "Bramha";
        mi.myMethod(name);

        //lambda with return type
        Addition addition = (a, b) -> {
            return a + b;
        };

        System.out.println("Addition of 10 and 20 is: " + addition.add(10, 20));

        //forEach method with lambda expression
        ArrayList<String> list = new ArrayList<>();
        list.add("Bramha");
        list.add("XYZ");
        list.add("ABC");
        list.add("PQR");

        list.forEach((n) -> {
            System.out.println(n);
        });
    }
}

/*
output:
Hello World
Hello Bramha
Addition of 10 and 20 is: 30
Bramha
XYZ
ABC
PQR
 */