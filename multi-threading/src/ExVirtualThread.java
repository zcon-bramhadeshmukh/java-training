package src;

import java.time.Duration;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class ExVirtualThread {

    public static void main(String[] args) throws InterruptedException {
        Thread singleVt = Thread.startVirtualThread(() -> {
            System.out.println("Running in: " + Thread.currentThread());
        });
        singleVt.join();

        try (ExecutorService executor = Executors.newVirtualThreadPerTaskExecutor()) {
            for (int i = 1; i <= 5; i++) {
                int taskId = i;
                executor.submit(() -> {
                    Thread.sleep(Duration.ofMillis(200));
                    System.out.println("Task " + taskId + " completed on " + Thread.currentThread());
                    return taskId;
                });
            }
        }
    }

}

/*
output:
Running in: VirtualThread[#21]/runnable@ForkJoinPool-1-worker-1
Task 1 completed on VirtualThread[#24]/runnable@ForkJoinPool-1-worker-4
Task 2 completed on VirtualThread[#25]/runnable@ForkJoinPool-1-worker-2
Task 4 completed on VirtualThread[#27]/runnable@ForkJoinPool-1-worker-3
Task 5 completed on VirtualThread[#28]/runnable@ForkJoinPool-1-worker-3
Task 3 completed on VirtualThread[#26]/runnable@ForkJoinPool-1-worker-1
 */