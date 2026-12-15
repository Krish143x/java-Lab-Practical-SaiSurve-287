
import java.util.Scanner;

class Q9 {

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

        int target = sc.nextInt();

        Node left = head;
        Node right = tail;

        boolean found = false;

        // Find pairs
        while (left != null && right != null && left != right
                && left.prev != right) {

            int sum = left.data + right.data;

            if (sum == target) {

                System.out.println(left.data + " " + right.data);

                found = true;

                left = left.next;
                right = right.prev;

            } else if (sum < target) {

                left = left.next;

            } else {

                right = right.prev;
            }
        }

        if (!found) {
            System.out.println("-1");
        }

        sc.close();
    }
}

