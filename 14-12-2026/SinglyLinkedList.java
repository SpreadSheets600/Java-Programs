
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
