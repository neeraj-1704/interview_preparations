package multithreading.LifeCycle;

class World2 extends Thread {
    @Override
    public void run(){
        System.out.println("Running the thread in the java....");
        for(int i = 0 ; i < 5 ; i++) {
           try {
               Thread.sleep(1000);
               System.out.println("Sleeping in the code for the every 1 sec");
           }catch (Exception e) {
               throw new RuntimeException(e);
           }
            System.out.println(i);
        }
    }
}

class MyThread extends  Thread {
    public MyThread(String name) {
        super(name);
    }
    public void run() {
        System.out.println(Thread.currentThread().getName() + " - Priority - " +Thread.currentThread().getPriority());
            String str = " ";
        for(int i = 0 ; i < 5; i++) {
            System.out.println("The treade is runing in the code");
                for(int j = 0; j < 300000000; j++) {
                    str += " a ";
                }
            try {
                Thread.sleep(100);
            }catch (Exception e) {
                throw new RuntimeException(e);
            }
        }
    }
}

class ThreadT1 extends  Thread {
    @Override
    public void run() {
        try {
            Thread.sleep(4000);
            System.out.println("Thead is running....");
        }catch (InterruptedException e){
            System.out.println(e);
            System.out.println("Thread is interrupted :"+e);
        };
    }
}

class ThreadYeild extends  Thread {

     public ThreadYeild(String name) {
        super(name);
    }

    @Override
    public void run() {
        for (int i = 0 ; i < 6 ; i++) {
            System.out.println(Thread.currentThread().getName()+ " is running ");
            Thread.yield();
        }
    }
}

class  DemonThread extends Thread {
    public DemonThread(String string ){
        super(string);
    }

    public void run() {
        System.out.println("Runing in the code java");
        while (true) {
            System.out.println("This is the name ");
        }
    }


}
public class UtilityMethodsThread {
    public static void main(String[] args) throws InterruptedException {
//        World2 w = new World2();
//        w.start();
//        w.join(); // main thread will wait for the finished w thread
//        System.out.println("main thread is running now");


        // setting the class priority for the codebase

//        MyThread t1 = new MyThread("Low Priority");
//        MyThread t2 = new MyThread("Medium Priority");
//        MyThread t3 = new MyThread("High Priority");

//
//        t3.setPriority(Thread.MAX_PRIORITY);
//        t2.setPriority(Thread.NORM_PRIORITY);
//        t1.setPriority(Thread.MIN_PRIORITY);
//
//        t1.start();
//        t2.start();
//        t3.start();



//        ThreadT1 t1 = new ThreadT1();
//        t1.start();
//        t1.interrupt();  // stoping at the smae time

//
//        ThreadYeild  t1 = new ThreadYeild("t1");
//        ThreadYeild t2 = new ThreadYeild("t2");
//
//        t1.start();
//        t2.start();



        // demon Thread in the java

        DemonThread d = new  DemonThread("d");
        // Must be called BEFORE start()
        d.setDaemon(true);

        d.start();
            System.out.println("Main done");



    }
}
