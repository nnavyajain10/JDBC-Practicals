
package jdbcpracticals;

class MyThread extends Thread {

    public void run() {
        for (int i = 1; i <= 5; i++) {
            System.out.println(getName() + " : " + i);
        }
    }
}

class MyRunnable implements Runnable {

    public void run() {
        for (int i = 1; i <= 5; i++) {
            System.out.println(
                Thread.currentThread().getName() + " : " + i
            );
        }
    }
}

public class Practical4_6 {

    public static void main(String[] args) {

        MyThread t1 = new MyThread();

        MyRunnable obj = new MyRunnable();
        Thread t2 = new Thread(obj);

        t1.setName("Thread Class");
        t2.setName("Runnable Interface");

        t1.start();
        t2.start();
    }
}
