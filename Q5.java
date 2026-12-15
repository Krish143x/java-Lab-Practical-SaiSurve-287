
import java.util.Scanner;

class Q5 {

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

        // Reverse Doubly Linked List
        Node current = head;
        Node temp = null;

        while (current != null) {

            temp = current.prev;
            current.prev = current.next;
            current.next = temp;

            current = current.prev;
        }

        // Update head
        if (temp != null) {
            head = temp.prev;
        }

        // Update tail
        tail = null;
        Node t = head;

        while (t != null) {
            tail = t;
            t = t.next;
        }

        // Print Forward
        t = head;

        while (t != null) {
            System.out.print(t.data + " ");
            t = t.next;
        }

        System.out.println();

        // Print Backward
        t = tail;

        while (t != null) {
            System.out.print(t.data + " ");
            t = t.prev;
        }

        sc.close();
    }
}
