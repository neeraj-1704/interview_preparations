package multithreading.Locks.ExplicitLock;

import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class RentrantLock {

    private double balance = 10000;
    private final Lock lock = new ReentrantLock();

    public void withdraw(int amount) {

        System.out.println(Thread.currentThread().getName()
                + " attempting to withdraw " + amount);

        try {

            if (lock.tryLock(1, TimeUnit.MILLISECONDS)) {

                try {

                    if (balance >= amount) {

                        System.out.println(Thread.currentThread().getName()
                                + " processing withdrawal...");

                        Thread.sleep(1000);

                        balance -= amount;

                        System.out.println(Thread.currentThread().getName()
                                + " completed withdrawal. Remaining balance = "
                                + balance);

                    } else {

                        System.out.println("Insufficient balance");

                    }

                } finally {

                    lock.unlock();

                }

            } else {

                System.out.println(Thread.currentThread().getName()
                        + " could not acquire the lock.");

            }

        } catch (InterruptedException e) {

            Thread.currentThread().interrupt();
            e.printStackTrace();

        }
    }

    public static void main(String[] args) {

        RentrantLock account = new RentrantLock();

        Runnable task = () -> account.withdraw(3000);

        new Thread(task, "Thread-1").start();
        new Thread(task, "Thread-2").start();
        new Thread(task, "Thread-3").start();
    }
}
