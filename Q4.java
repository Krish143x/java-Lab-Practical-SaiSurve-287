
import java.util.Scanner;

class Q4 {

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

        int k = sc.nextInt();

        // Find node at position K
        Node temp = head;

        for (int i = 1; i < k; i++) {
            temp = temp.next;
        }

        // Delete the node
        if (temp.prev != null) {
            temp.prev.next = temp.next;
        } else {
            head = temp.next;
        }

        if (temp.next != null) {
            temp.next.prev = temp.prev;
        } else {
            tail = temp.prev;
        }

        // Check if list is empty
        if (head == null) {
            System.out.println("Empty");
        } else {

            // Print Forward
            temp = head;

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
        }

        sc.close();
    }
}
