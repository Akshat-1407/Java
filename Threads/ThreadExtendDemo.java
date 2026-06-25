class OddThread extends Thread {
    OddThread(String name) {
        super(name);
    }
    public void run() {
        String threadName = Thread.currentThread().getName();
        System.out.println(threadName + " starts --");
        for (int i = 1; i < 10; i+=2) {
            try {
                System.out.println(threadName + ": " + i);
                Thread.sleep(2000);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
        System.out.println("-- " + threadName + " ends.");
    }
}

class EvenThread extends Thread {
    EvenThread(String name) {
        super(name);
    }
    public void run() {
        String threadName = Thread.currentThread().getName();
        System.out.println(threadName + " starts --");
        for (int i = 0; i < 10; i+=2) {
            try {
                System.out.println(threadName + ": " + i);
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
        System.out.println("-- " + threadName + " ends.");
    }
}

public class ThreadExtendDemo {
    public static void main(String[] args) {

        OddThread odd = new OddThread("OddThread");
        EvenThread even = new EvenThread("EvenThread");

        even.start();
        odd.start();
    }
}