
package jdbcpracticals;

class MyWorker extends Thread {

    public void run() {
        try {
            System.out.println("Worker is Running");

            Thread.sleep(2000);

            System.out.println("Worker Completed");

        } catch (InterruptedException e) {
            System.out.println(e);
        }
    }
}

class WaitingThread extends Thread {

    public void run() {
        synchronized (this) {
            try {
                wait();
            } catch (InterruptedException e) {
                System.out.println(e);
            }
        }
    }
}

class DaemonThread extends Thread {

    public void run() {
        while (true) {
            System.out.println("Daemon Thread Running");

            try {
                Thread.sleep(500);
            } catch (InterruptedException e) {
                break;
            }
        }
    }
}

public class Practical10_12 {

    public static void main(String[] args) throws Exception {

        MyWorker t1 = new MyWorker();

        System.out.println("NEW: " + t1.getState());

        t1.start();

        Thread.sleep(100);
        System.out.println("TIMED_WAITING: " + t1.getState());

        t1.join();

        System.out.println("TERMINATED: " + t1.getState());

        WaitingThread t2 = new WaitingThread();
        t2.start();

        while (t2.getState() != Thread.State.WAITING) {
            Thread.yield();
        }

        System.out.println("WAITING: " + t2.getState());

        synchronized (t2) {
            t2.notify();
        }

        t2.join();

        System.out.println("Waiting Thread: " + t2.getState());

        DaemonThread t3 = new DaemonThread();

        t3.setDaemon(true);

        System.out.println("Is Daemon: " + t3.isDaemon());

        t3.start();

        Thread.sleep(1000);

        System.out.println("Daemon State: " + t3.getState());

        System.out.println("Main Thread Completed");
    }
}
