import java.util.Scanner;

public class Question8DoublyLinkedList {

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

    static class DoublyLinkedList {
        Node head;
        Node tail;

        void insertAtEnd(int value) {
            Node newNode = new Node(value);

            if (head == null) {
                head = newNode;
                tail = newNode;
                return;
            }

            newNode.prev = tail;
            tail.next = newNode;
            tail = newNode;
        }

        boolean isPalindrome() {
            if (head == null) {
                return true;
            }

            Node left = head;
            Node right = tail;

            while (left != right && left.prev != right) {
                if (left.data != right.data) {
                    return false;
                }
                left = left.next;
                right = right.prev;
            }

            return true;
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        if (!scanner.hasNextInt()) {
            scanner.close();
            return;
        }
        int n = scanner.nextInt();

        DoublyLinkedList list = new DoublyLinkedList();

        for (int i = 0; i < n; i++) {
            if (scanner.hasNextInt()) {
                list.insertAtEnd(scanner.nextInt());
            }
        }

        System.out.println(list.isPalindrome() ? "Yes" : "No");

        scanner.close();
    }
}
