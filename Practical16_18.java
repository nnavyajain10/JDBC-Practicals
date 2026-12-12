
package jdbcpracticals;

class BankAccount {

    int balance = 1000;

    // Using synchronized block
    void deposit(int amount) {
        synchronized (this) {
            balance = balance + amount;
        }
    }

    void withdraw(int amount) {
        synchronized (this) {
            balance = balance - amount;
        }
    }
}

class BlockWorker extends Thread {

    BankAccount account;

    BlockWorker(BankAccount account) {
        this.account = account;
    }

    public void run() {
        for (int i = 1; i <= 1000; i++) {
            account.deposit(10);
            account.withdraw(5);
        }
    }
}

class MethodAccount {

    int balance = 1000;

    synchronized void deposit(int amount) {
        balance = balance + amount;
    }

    synchronized void withdraw(int amount) {
        balance = balance - amount;
    }
}

class MethodWorker extends Thread {

    MethodAccount account;

    MethodWorker(MethodAccount account) {
        this.account = account;
    }

    public void run() {
        for (int i = 1; i <= 1000; i++) {
            account.deposit(10);
            account.withdraw(5);
        }
    }
}

public class Practical16_18 {

    public static void main(String[] args)
            throws InterruptedException {

        // Synchronized Block
        BankAccount b = new BankAccount();

        BlockWorker t1 = new BlockWorker(b);
        BlockWorker t2 = new BlockWorker(b);

        t1.start();
        t2.start();

        t1.join();
        t2.join();

        System.out.println("Using Synchronized Block: " + b.balance);

        // Synchronized Method
        MethodAccount m = new MethodAccount();

        MethodWorker t3 = new MethodWorker(m);
        MethodWorker t4 = new MethodWorker(m);

        t3.start();
        t4.start();

        t3.join();
        t4.join();

        System.out.println("Using Synchronized Method: " + m.balance);
    }
}
