package src;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class ExThreadPool {
    public static void main(String[] args) {
        ExecutorService executor = Executors.newFixedThreadPool(5);//creating a pool of 5 threads
        for (int i = 0; i < 10; i++) {
            Runnable worker = new WorkerThread(i);
            executor.execute(worker);
        }
        executor.shutdown();

    }
}

class WorkerThread implements Runnable {
    int id;

    WorkerThread(int id) {
        this.id = id;
    }

    public void run() {
        try {
            Thread.sleep(2000);
            System.out.println(id + "th thread.");
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
}

/*
output:
4th thread.
3th thread.
1th thread.
2th thread.
0th thread.
8th thread.
6th thread.
9th thread.
5th thread.
7th thread.
 */