package src;

public class ExDaemonThread extends Thread {
    public void run() {
        if (Thread.currentThread().isDaemon()) {
            System.out.println("daemon thread work");
        } else {
            System.out.println("user thread work");
        }
    }

    public static void main(String[] args) {
        ExDaemonThread t1 = new ExDaemonThread();
        ExDaemonThread t2 = new ExDaemonThread();
        ExDaemonThread t3 = new ExDaemonThread();

        t1.setDaemon(true);//we can't make it a daemon after calling start()

        t1.start();
        t2.start();
        t3.start();
    }
}

/*
output:
daemon thread work
user thread work
user thread work
 */
