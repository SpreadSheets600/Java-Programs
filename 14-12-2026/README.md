# Programming Exercises - December 14, 2026

## Experiment 1 : Write a Java program to validate a person's age and nationality using a custom exception.

### Code :

```java

import java.util.Scanner;

class MyException extends Exception {

    MyException(String s) {
        System.out.println(s);
    }
}

public class ExceptionHandling {

    public static void main(String args[]) {
        Scanner scanner = new Scanner(System.in);
        Scanner scanInt = new Scanner(System.in);

        try {
            System.out.print("Enter Your Nationality: ");
            String nation = scanner.nextLine();

            System.out.print("Enter Your Age: ");
            int age = scanInt.nextInt();

            if ((age < 18) || !(nation.equals("Indian"))) {
                MyException e = new MyException("You Are Not Indian Or You Are Not Old Enough");
                throw e;
            }
        } catch (MyException e) {
            System.out.print("To Continue Please Enter Valid Nationality And Age ~");

            System.out.print("Enter Your Nationality: ");
            String nation = scanner.nextLine();

            System.out.print("Enter Your Age: ");
            int age = scanInt.nextInt();
        }
    }
}
```

### Output :

```text
Enter Your Nationality: American
Enter Your Age: 20
You are not Indian or you are not old enough
To continue please enter valid country or age
Enter Your Nationality: Indian
Enter Your Age: 25
```

## Experiment 2 : Write a Java program to implement a singly linked list with insert at end and display operations.

### Code :

```java

import java.util.Scanner;

class Node {

    int data;
    Node next;
}

class LinkedList {

    Node head = null;
    Scanner sc = new Scanner(System.in);

    void insertAtend() {
        Node n, temp;
        n = new Node();

        System.out.print("Enter The data: ");

        n.data = sc.nextInt();
        n.next = null;

        if (head == null) {
            head = n;
        } else {
            temp = head;

            while (temp.next != null) {
                temp = temp.next;
            }

            temp.next = n;
        }
    }

    void display() {

        Node temp = head;

        if (head == null) {
            System.out.println("The List is Empty");
        } else {
            while (temp != null) {
                System.out.print(temp.data + " ");
                temp = temp.next;
            }
        }
    }
}

class SinglyLinkedList {

    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        int choice;

        LinkedList ll = new LinkedList();

        System.out.println("1 to Insert  2 to Display");

        while (true) {
            System.out.println("Enter your choice");
            choice = sc.nextInt();

            if (choice == 1) {
                ll.insertAtend();
            } else if (choice == 2) {
                ll.display();
            } else {
                System.exit(0);
            }
        }
    }
}
```

### Output :

```text
1 to Insert  2 to Display
Enter your choice
1
Enter The data: 10
Enter your choice
1
Enter The data: 20
Enter your choice
2
10 20 Enter your choice
3
```

## Experiment 3 : Write a Java program to demonstrate thread synchronization using a shared bank account.

### Code :

```java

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
```

### Output :

```text
Debojit Is Trying To Withdraw: Rs 700
Debojit Successfully Withdrew.
Current Balance: Rs 300
Arthur Is Trying To Withdraw: Rs 500
Transaction Failed For Arthur: Insufficient Funds!
Current Balance: Rs 300
Kratos Is Trying To Deposit: Rs 300
Kratos Successfully Deposited.
Current Balance: Rs 600
```

## Experiment 4 : Write a Java program to add elements in an ArrayList.

### Code :

```java

import java.util.ArrayList;

public class ArrayListDemo {

    public static void main(String args[]) {
        ArrayList<String> arr = new ArrayList<>();

        arr.add("Banana");
        arr.add("Ferrari");
        arr.add("Godzilla");
        arr.add("Ambulance");
        arr.add("Forest");

        System.out.print(arr);
    }
}
```

### Output :

```text
[Banana, Ferrari, Godzilla, Ambulance, Forest]
```

## Experiment 5 : Write a Java program to declare inner classes.

### Code :

```java

class CPU {

    double price;

    class Processor {

        double cores;
        String manufacturer;

        double getCache() {
            return 3.5;
        }
    }

    protected class RAM {

        double memory;
        String manufacturer;

        double getClockspeed() {
            return 6.3;
        }
    }
}

class InnerClass {

    public static void main(String[] args) {
        CPU cpu = new CPU();

        CPU.Processor proce = cpu.new Processor();
        CPU.RAM ram = cpu.new RAM();

        System.out.println("Processor Cache= " + proce.getCache());
        System.out.println("Ram Clock Speed= " + ram.getClockspeed());
    }

}
```

### Output :

```text
Processor Cache= 3.5
Ram Clock Speed= 6.3
```
