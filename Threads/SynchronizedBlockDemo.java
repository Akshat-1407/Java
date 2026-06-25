class Counter {

    private int count = 0;

    public void increment() {

        synchronized(this) {
            count++;
        }
    }

    public void display() {
        System.out.println("Count = " + count);
    }
}

public class SynchronizedBlockDemo {
    public static void main(String[] args) {

        Counter c = new Counter();

        Thread t1 = new Thread(() -> {
            for(int i = 0; i < 1000; i++) {
                c.increment();
            }
        });

        Thread t2 = new Thread(() -> {
            for(int i = 0; i < 1000; i++) {
                c.increment();
            }
        });

        t1.start();
        t2.start();

        try {
            t1.join();
            t2.join();
        } catch(Exception e) {}

        c.display();
    }
}