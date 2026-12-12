
package jdbcpracticals;

import java.util.*;

class SharedBuffer {

    Queue<Integer> buffer = new LinkedList<>();
    int size = 3;

    synchronized void produce(int item) throws InterruptedException {

        while (buffer.size() == size) {
            System.out.println("Buffer Full! Producer Waiting...");
            wait();
        }

        buffer.add(item);

        System.out.println("Produced: " + item);
        System.out.println("Buffer: " + buffer);

        notifyAll();
    }

    synchronized void consume() throws InterruptedException {

        while (buffer.isEmpty()) {
            System.out.println("Buffer Empty! Consumer Waiting...");
            wait();
        }

        int item = buffer.remove();

        System.out.println("Consumed: " + item);
        System.out.println("Buffer: " + buffer);

        notify();
    }
}

class Producer extends Thread {

    SharedBuffer b;

    Producer(SharedBuffer b) {
        this.b = b;
    }

    public void run() {
        try {
            for (int i = 1; i <= 5; i++) {
                b.produce(i);
                Thread.sleep(500);
            }
        } catch (InterruptedException e) {
            System.out.println(e);
        }
    }
}

class Consumer extends Thread {

    SharedBuffer b;

    Consumer(SharedBuffer b) {
        this.b = b;
    }

    public void run() {
        try {
            for (int i = 1; i <= 5; i++) {
                b.consume();
                Thread.sleep(1000);
            }
        } catch (InterruptedException e) {
            System.out.println(e);
        }
    }
}

public class Practical19_21 {

    public static void main(String[] args) {

        SharedBuffer b = new SharedBuffer();

        Producer p = new Producer(b);
        Consumer c = new Consumer(b);

        p.start();
        c.start();
    }
}
