package multithreading.Create;

public class Threadcreation {
    public static void main(String[] args) {
        int a = 4 ;
        int b = 5, c;
        c = a + b ;
        System.out.println("The result is the change in the  : "+c);
        ThreadSub s = new ThreadSub();

        Thread t = new Thread(s);
        t.start();


        System.out.println("By the Thread class in the java");

        ThreadClassExpample t1 = new ThreadClassExpample();
        t1.start();

    }
}
