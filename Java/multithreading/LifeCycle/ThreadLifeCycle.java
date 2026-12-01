package multithreading.LifeCycle;

class World implements Runnable  {
    @Override
    public void run() {
        try {
           // System.out.println("Sub=thread is sleeping for the 6 ms ");
            System.out.println("RUNNING");

            Thread.sleep(8000);

            System.out.println("Current Thread: " + Thread.currentThread().getName());
        }catch (InterruptedException e){
            System.out.println(e);// spleeing the sub -thread in the java
        }

    }
}

public class ThreadLifeCycle {
    public static void main(String[] args) throws  InterruptedException {

        //System.out.println("This is my main thread.");
        World w1 = new World();  // new Thread
        // Create a Thread object and pass the Runnable object
        Thread t1 = new Thread(w1);  // new state
        // Start the new thread
        //t1.start();  // Runnable - going to run the thread
        System.out.println("Sub Thread: " +t1.getState());
        System.out.println("Main Thread: " + Thread.currentThread().getName());
        t1.start();  // Runnable - going to run the thread
        System.out.println("Sub Thread: " +t1.getState());
        Thread.sleep(400);
        System.out.println("Sub Thread: " +t1.getState());
        t1.join();
        System.out.println("Thread state now after the join method :"+t1.getState());

    }
}