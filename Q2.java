
import java.util.Scanner;

class Main {

    static class Node {
        int data;
        Node prev;
        Node next;

        Node(int data) {
            this.data = data;
            this.prev = null;
            this.next = null;
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        Node head = null;
        Node tail = null;

        // Create Doubly Linked List
        for (int i = 0; i < n; i++) {

            int value = sc.nextInt();
            Node newNode = new Node(value);

            if (head == null) {
                head = newNode;
                tail = newNode;
            } else {
                tail.next = newNode;
                newNode.prev = tail;
                tail = newNode;
            }
        }

        int x = sc.nextInt();
        int y = sc.nextInt();

        // Insert X at beginning
        Node newHead = new Node(x);

        newHead.next = head;

        if (head != null) {
            head.prev = newHead;
        } else {
            tail = newHead;
        }

        head = newHead;

        // Insert Y at end
        Node newTail = new Node(y);

        newTail.prev = tail;

        if (tail != null) {
            tail.next = newTail;
        } else {
            head = newTail;
        }

        tail = newTail;

        // Print Forward
        Node temp = head;

        while (temp != null) {
            System.out.print(temp.data + " ");
            temp = temp.next;
        }

        System.out.println();

        // Print Backward
        temp = tail;

        while (temp != null) {
            System.out.print(temp.data + " ");
            temp = temp.prev;
        }

        sc.close();
    }
}
