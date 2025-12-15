import java.util.concurrent.CopyOnWriteArrayList;

class ListTask implements Runnable {
    private CopyOnWriteArrayList<Integer> list;

    public ListTask(CopyOnWriteArrayList<Integer> list) {
        this.list = list;
    }

    public void run() {
        // Writing to the list
        for (int i = 1; i <= 5; i++) {
            list.add(i);
            System.out.println(Thread.currentThread().getName() +
                    " added: " + i);
        }

        // Reading from the list
        for (Integer num : list) {
            System.out.println(Thread.currentThread().getName() +
                    " reading: " + num);
        }
    }
}

public class LabTask3 {
    public static void main(String[] args) {
        CopyOnWriteArrayList<Integer> sharedList =
                new CopyOnWriteArrayList<>();

        Thread t1 = new Thread(new ListTask(sharedList), "Thread-1");
        Thread t2 = new Thread(new ListTask(sharedList), "Thread-2");
        Thread t3 = new Thread(new ListTask(sharedList), "Thread-3");

        t1.start();
        t2.start();
        t3.start();
    }
}
