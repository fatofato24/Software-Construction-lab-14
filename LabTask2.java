class Counter {
    private int count = 0;

    // synchronized method to ensure thread safety
    public synchronized void increment() {
        count++;
    }

    public int getCount() {
        return count;
    }
}

class CounterThread implements Runnable {
    private Counter counter;

    public CounterThread(Counter counter) {
        this.counter = counter;
    }

    public void run() {
        for (int i = 1; i <= 100; i++) {
            counter.increment();
        }
    }
}

public class LabTask2 {
    public static void main(String[] args) {
        Counter sharedCounter = new Counter();

        Thread t1 = new Thread(new CounterThread(sharedCounter));
        Thread t2 = new Thread(new CounterThread(sharedCounter));
        Thread t3 = new Thread(new CounterThread(sharedCounter));

        t1.start();
        t2.start();
        t3.start();

        try {
            // wait for all threads to finish
            t1.join();
            t2.join();
            t3.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        System.out.println("Final Counter Value: " + sharedCounter.getCount());
    }
}
