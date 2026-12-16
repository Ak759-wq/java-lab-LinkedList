import java.util.Scanner;

public class Question2(DoublyLinkedList) {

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

        void insertAtBeginning(int value) {
            Node newNode = new Node(value);

            if (head == null) {
                head = newNode;
                tail = newNode;
                return;
            }

            newNode.next = head;
            head.prev = newNode;
            head = newNode;
        }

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

        void printForward() {
            Node current = head;
            while (current != null) {
                System.out.print(current.data);
                if (current.next != null) {
                    System.out.print(" ");
                }
                current = current.next;
            }
            System.out.println();
        }

        void printBackward() {
            Node current = tail;
            while (current != null) {
                System.out.print(current.data);
                if (current.prev != null) {
                    System.out.print(" ");
                }
                current = current.prev;
            }
            System.out.println();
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

        if (scanner.hasNextInt()) {
            int x = scanner.nextInt();
            list.insertAtBeginning(x);
        }

        if (scanner.hasNextInt()) {
            int y = scanner.nextInt();
            list.insertAtEnd(y);
        }

        list.printForward();
        list.printBackward();

        scanner.close();
    }
}