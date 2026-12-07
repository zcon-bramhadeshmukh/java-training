package src;

interface MyInterface2 {

    void myMethod(String name);

    //default method in functional interface
    default void defaultMethod() {
        System.out.println("default method");
    }

    //static method in functional interface
    static void staticMethod() {
        System.out.println("static method");
    }
}

public class FunctionalInterface {

    public static void main(String[] args) {
        MyInterface2.staticMethod();

        MyInterface2 myInterface = (name) -> {
            System.out.println("Hello " + name);
        };
        myInterface.myMethod("Bramha");
        myInterface.defaultMethod();
    }
}


/*
output:
static method
Hello Bramha
default method
 */