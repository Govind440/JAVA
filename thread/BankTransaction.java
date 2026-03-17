class BankAccount {
    private int balance;

    public BankAccount(int balance) {
        this.balance = balance;
    }

    // Synchronized Withdraw Method to Prevent Race Condition
    public synchronized void withdraw(String user, int amount) {
        System.out.println(user + " is trying to withdraw ₹" + amount);

        if (balance >= amount) {
            System.out.println("Withdrawal successful for " + user);

            try {
                Thread.sleep(1000);  // Simulating transaction delay
            } catch (InterruptedException e) {
                e.printStackTrace();
            }

            balance -= amount;
            System.out.println(user + " withdrew ₹" + amount + " | Remaining Balance: ₹" + balance);
        } else {
            System.out.println("Insufficient Balance for " + user + " | Current Balance: ₹" + balance);
        }
    }
}

class WithdrawTask extends Thread {
    BankAccount account;
    String user;
    int amount;

    WithdrawTask(BankAccount account, String user, int amount) {
        this.account = account;
        this.user = user;
        this.amount = amount;
    }

    @Override
    public void run() {
        account.withdraw(user, amount);
    }
}

public class BankTransaction {
    public static void main(String[] args) {

        BankAccount account = new BankAccount(10000); // Initial Balance

        // Multiple Users Withdrawing from Same Account
        WithdrawTask t1 = new WithdrawTask(account, "Govind", 6000);
        WithdrawTask t2 = new WithdrawTask(account, "Kartik", 5000);
        WithdrawTask t3 = new WithdrawTask(account, "Deepak", 3000);

        t1.start();
        t2.start();
        t3.start();
    }
}
