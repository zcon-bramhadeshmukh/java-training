package src;

public class ExThreadGroup {
    public static void main(String[] args) {

        ThreadGroup tg = new ThreadGroup("MyThreadGroup");

        MyTask wt1 = new MyTask(tg, "First");
        MyTask wt2 = new MyTask(tg, "Second");
        wt1.start();
        wt2.start();
    }
}

class MyTask extends Thread {
    MyTask(ThreadGroup group, String name) {
        super(group, name);
    }

    public void run() {
        System.out.println("Thread running: " + Thread.currentThread().getName());
    }
}

/*
output:
Thread running: First
Thread running: Second
 */