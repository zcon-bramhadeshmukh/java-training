package src;

import java.util.concurrent.CompletableFuture;

public class ExCompaletableFuture {

    public static void main(String[] args) throws Exception {

        //supplyAsync() Executes a task asynchronously and returns a result
        CompletableFuture<Integer> id = CompletableFuture.supplyAsync(() -> 10);
        System.out.println("supplyAsync(): " + id.get());

        //runAsync() Executes a task asynchronously without returning a result
        CompletableFuture<Void> nothing = CompletableFuture.runAsync(() -> {
            try {
                System.out.println("runAsync(): executing");
                Thread.sleep(2000);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        });
        nothing.get();
        System.out.println("runAsync(): completed");

        //thenApply() Transforms the result
        CompletableFuture<String> username = id.thenApply((user) -> "User" + user);
        System.out.println("thenApply(): " + username.get());

        //thenAccept() Consumes the result without returning anything
        id.thenAccept((value) -> System.out.println("thenAccept(): " + value)).get();

        //thenRun() Executes another task without using the previous result
        id.thenRun(() -> {
            try {
                System.out.println("thenRun(): executing");
                Thread.sleep(100);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }).get();
        System.out.println("thenRun(): completed");

        //thenCompose() Chains another asynchronous operation
        String composed = id.thenCompose(user ->
                CompletableFuture.supplyAsync(() ->
                        "Employee ID: " + user)).get();
        System.out.println("thenCompose(): " + composed);

        //thenCombine() Combines results from two independent futures
        String combined = id.thenCombine(username, (uid, uname) ->
                "User Id: " + uid + " Name: " + uname).get();
        System.out.println("thenCombine(): " + combined);

        //exceptionally() Handles exceptions
        CompletableFuture<Integer> exceptionalResult = id.exceptionally((e) -> 1);
        System.out.println("exceptionally(): " + exceptionalResult.get());

        //allOf() Waits for multiple futures to complete
        CompletableFuture<String> f1 =
                CompletableFuture.supplyAsync(() -> "Task 1");

        CompletableFuture<String> f2 =
                CompletableFuture.supplyAsync(() -> "Task 2");

        CompletableFuture<String> f3 =
                CompletableFuture.supplyAsync(() -> "Task 3");

        CompletableFuture<Void> allFuture =
                CompletableFuture.allOf(f1, f2, f3);

        allFuture.get();

        System.out.println("All tasks completed:");
        System.out.println("f1: " + f1.get());
        System.out.println("f2: " + f2.get());
        System.out.println("f3: " + f3.get());

        //anyOf() Completes when any one future completes
        Object firstCompleted = CompletableFuture.anyOf(f1, f3).get();
        System.out.println("anyOf(): " + firstCompleted);
    }

}
