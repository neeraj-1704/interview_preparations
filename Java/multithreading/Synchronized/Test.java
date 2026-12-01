package multithreading.Synchronized;

public class Test {

    public static void main(String[] args) {
        Counter c = new Counter();
        MyThread t = new MyThread(c);
        MyThread t1 = new MyThread(c);

        t.start();
        t1.start();

        try{

            t.join();
            t1.join();

        }catch (Exception e){

        }
        System.out.println(c.getCount());




    }
}
