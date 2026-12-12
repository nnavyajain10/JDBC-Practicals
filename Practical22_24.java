
package jdbcpracticals;

import java.util.concurrent.*;

class MyTask implements Runnable {

    int taskNumber;

    MyTask(int taskNumber) {
        this.taskNumber = taskNumber;
    }

    public void run() {
        System.out.println("Task " + taskNumber +
            " executed by " + Thread.currentThread().getName());
    }
}

public class Practical22_24 {

    public static void main(String[] args) {

        ExecutorService executor =
            Executors.newFixedThreadPool(3);

        for (int i = 1; i <= 5; i++) {
            executor.submit(new MyTask(i));
        }

        executor.shutdown();

        try {
            executor.awaitTermination(1, TimeUnit.MINUTES);
            System.out.println("All Tasks Completed!");
        } catch (InterruptedException e) {
            System.out.println(e);
        }
    }
}
