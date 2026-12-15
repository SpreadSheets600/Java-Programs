
class BankAccount {

    private int balance;

    public BankAccount(int initialBalance) {
        this.balance = initialBalance;
    }

    public synchronized void deposit(String userName, int amount) {
        System.out.println(userName + " Is Trying To Deposit: Rs " + amount);

        try {
            Thread.sleep(500);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            System.out.println(userName + "'s Transition Was Interrupted.");
            return;
        }

        balance += amount;

        System.out.println(userName + " Successfully Deposited.");
        System.out.println("Current Balance: Rs " + balance);
    }

    public synchronized void withdraw(String userName, int amount) {
        System.out.println(userName + " Is Trying To Withdraw: Rs " + amount);

        try {
            Thread.sleep(500);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            System.out.println(userName + "'s Transition Was Interrupted.");
            return;
        }

        if (balance >= amount) {
            balance -= amount;

            System.out.println(userName + " Successfully Withdrew.");
            System.out.println("Current Balance: Rs " + balance);
        } else {
            System.out.println("Transaction Failed For " + userName + ": Insufficient Funds!");
            System.out.println("Current Balance: Rs " + balance);
        }
    }
}

class TransactionTask implements Runnable {

    private BankAccount account;
    private boolean isDeposit;
    private String userName;
    private int amount;

    public TransactionTask(BankAccount account, String userName, boolean isDeposit, int amount) {
        this.account = account;
        this.userName = userName;
        this.isDeposit = isDeposit;
        this.amount = amount;
    }

    public void run() {
        if (isDeposit) {
            account.deposit(userName, amount);
        } else {
            account.withdraw(userName, amount);
        }
    }
}

class BankingSystem {

    public static void main(String[] args) {
        BankAccount sharedAccount = new BankAccount(1000);

        Thread t1 = new Thread(
                new TransactionTask(sharedAccount, "Debojit", false, 700)
        );

        Thread t2 = new Thread(
                new TransactionTask(sharedAccount, "Arthur", false, 500)
        );

        Thread t3 = new Thread(
                new TransactionTask(sharedAccount, "Kratos", true, 300)
        );

        t1.start();
        t2.start();
        t3.start();
    }
}
