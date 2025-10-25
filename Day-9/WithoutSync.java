class Account {
    int balance = 1000;

    synchronized void withdraw(int amount) {
        if (balance >= amount) {
            System.out.println(Thread.currentThread().getName() + " withdrawing " + amount);
            balance -= amount;
            System.out.println(Thread.currentThread().getName() + " new balance: " + balance);
        } else {
            System.out.println("Insufficient balance");
        }
    }
}

public class WithoutSync {
    public static void main(String[] args) {
        Account acc = new Account();

        Thread t1 = new Thread(() -> acc.withdraw(700), "User1");
        Thread t2 = new Thread(() -> acc.withdraw(700), "User2");

        t1.start();
        t2.start();
    }
}