import java.util.Random;

class BankAccount {
    private int balance = 1000; // initial balance

    // synchronized deposit method
    public synchronized void deposit(int amount) {
        balance += amount;
        System.out.println(Thread.currentThread().getName()
                + " deposited: " + amount
                + " | Balance: " + balance);
    }

    // synchronized withdraw method
    public synchronized void withdraw(int amount) {
        if (balance >= amount) {
            balance -= amount;
            System.out.println(Thread.currentThread().getName()
                    + " withdrew: " + amount
                    + " | Balance: " + balance);
        } else {
            System.out.println(Thread.currentThread().getName()
                    + " tried to withdraw: " + amount
                    + " | Insufficient balance");
        }
    }

    public int getBalance() {
        return balance;
    }
}

class Client implements Runnable {
    private BankAccount account;
    private Random random = new Random();

    public Client(BankAccount account) {
        this.account = account;
    }

    public void run() {
        for (int i = 1; i <= 5; i++) {
            int amount = random.nextInt(500) + 1;

            if (random.nextBoolean()) {
                account.deposit(amount);
            } else {
                account.withdraw(amount);
            }

            try {
                Thread.sleep(200);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
}

public class LabTask4 {
    public static void main(String[] args) {
        BankAccount account = new BankAccount();

        Thread c1 = new Thread(new Client(account), "Client-1");
        Thread c2 = new Thread(new Client(account), "Client-2");
        Thread c3 = new Thread(new Client(account), "Client-3");

        c1.start();
        c2.start();
        c3.start();

        try {
            c1.join();
            c2.join();
            c3.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        System.out.println("\nFinal Account Balance: " + account.getBalance());
    }
}
