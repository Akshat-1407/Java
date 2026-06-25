class OddThread implements Runnable {

    public void run() {
        String threadName = Thread.currentThread().getName();
        System.out.println(threadName + " starts --");
        for (int i = 1; i <= 10; i+=2) {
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

class EvenThread implements Runnable {
    public void run() {
        String threadName = Thread.currentThread().getName();
        System.out.println(threadName + " starts --");
        for (int i = 0; i <= 10; i+=2) {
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

public class RunnableImplementDemo {
    public static void main(String[] args) {
        Runnable odd = new OddThread();
        Runnable even = new EvenThread();

        Thread t1 = new Thread(even, "Even Thread");
        Thread t2 = new Thread(odd, "Odd Thread");

        t1.start();
        t2.start();
    }
}