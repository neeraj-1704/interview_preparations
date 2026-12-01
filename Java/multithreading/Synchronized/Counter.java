package multithreading.Synchronized;

public class Counter {

    private int count = 0;


    // blocking the critical sections
    // mutual exclusions
    public synchronized void increment() {
        count++;
    }

    public int getCount(){
        return count;
    }



}
