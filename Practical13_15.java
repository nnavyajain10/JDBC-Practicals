
package jdbcpracticals;

class CounterDemo {

    int count = 0;

    void increment() {
        int temp = count;
        Thread.yield();
        count = temp + 1;
    }

    synchronized void synchronizedIncrement() {
        count++;
    }
}

class CounterWorker extends Thread {

    CounterDemo c;
    boolean sync;

    CounterWorker(CounterDemo c, boolean sync) {
        this.c = c;
        this.sync = sync;
    }

    public void run() {
        for (int i = 1; i <= 10000; i++) {
            if (sync) {
                c.synchronizedIncrement();
            } else {
                c.increment();
            }
        }
    }
}

public class Practical13_15 {

    public static void main(String[] args)
            throws InterruptedException {

        CounterDemo c1 = new CounterDemo();

        CounterWorker t1 = new CounterWorker(c1, false);
        CounterWorker t2 = new CounterWorker(c1, false);

        t1.start();
        t2.start();

        t1.join();
        t2.join();

        System.out.println("Without Synchronization: " + c1.count);

        CounterDemo c2 = new CounterDemo();

        CounterWorker t3 = new CounterWorker(c2, true);
        CounterWorker t4 = new CounterWorker(c2, true);

        t3.start();
        t4.start();

        t3.join();
        t4.join();

        System.out.println("With Synchronization: " + c2.count);
    }
}
