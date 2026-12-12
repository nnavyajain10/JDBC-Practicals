
package jdbcpracticals;

class FirstThread extends Thread {

    public void run() {
        try {
            for (int i = 1; i <= 5; i++) {
                System.out.println("First Thread: " + i);
                Thread.sleep(500);
            }
        } catch (InterruptedException e) {
            System.out.println("First Thread Interrupted");
        }
    }
}

class SecondThread extends Thread {

    public void run() {
        try {
            for (int i = 1; i <= 5; i++) {
                System.out.println("Second Thread: " + i);
                Thread.sleep(500);
            }
        } catch (InterruptedException e) {
            System.out.println("Second Thread Interrupted");
        }
    }
}

class ThirdThread extends Thread {

    public void run() {
        try {
            System.out.println("Third Thread is Sleeping...");
            Thread.sleep(3000);
            System.out.println("Third Thread Completed");
        } catch (InterruptedException e) {
            System.out.println("Third Thread Interrupted!");
        }
    }
}

public class Practical7_9 {

    public static void main(String[] args) {

        FirstThread t1 = new FirstThread();
        SecondThread t2 = new SecondThread();
        ThirdThread t3 = new ThirdThread();

        t1.start();
        t2.start();
        t3.start();

        try {
            Thread.sleep(500);
            t3.interrupt();

            t1.join();
            System.out.println("First Thread Finished");

            t2.join();
            System.out.println("Second Thread Finished");

            t3.join();
            System.out.println("All Threads Completed");

        } catch (InterruptedException e) {
            System.out.println(e);
        }
    }
}
