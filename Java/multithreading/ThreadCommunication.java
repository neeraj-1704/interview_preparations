package multithreading;


class SharedResources {
    private int data;
    private  boolean hadData;
    public int consume() {
        return  data;
    }
    public void produce(int value) {

    }
}


class  Producer implements  Runnable {
    private  SharedResources resources;

    public Producer(SharedResources resources){
        this.resources = resources;
    }

    @Override
    public void run() {
        for(int i = 0 ; i < 1000; i++){
            resources.produce(i);
            System.out.println("Produced : "+i);
        }
    }

}


class  Consumer  implements  Runnable {
    private  SharedResources resources;

    public Consumer(SharedResources resources){
        this.resources = resources;
    }

    @Override
    public void run() {
        for(int i = 0 ; i < 1000; i++){
           int value = resources.consume();
            System.out.println("Produced : "+value);
        }
    }


}

public class ThreadCommunication {

    public static void main(String[] args) {
        SharedResources rs = new SharedResources();
        Thread producerThread = new Thread(new Producer(rs));
        Thread consumerThread = new Thread(new Consumer(rs));
        producerThread.start();
        consumerThread.start();
    }

}
