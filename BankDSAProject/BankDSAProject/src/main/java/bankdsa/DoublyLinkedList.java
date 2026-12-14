package bankdsa;

// DSA 6: Doubly Linked List. Supports forward and backward history navigation.
public class DoublyLinkedList<T> {
    private static class Node<T> {
        T data;
        Node<T> previous, next;
        Node(T data) { this.data = data; }
    }

    private Node<T> head, tail;

    public void add(T value) {
        Node<T> node = new Node<>(value);
        if (head == null) head = tail = node;
        else {
            tail.next = node;
            node.previous = tail;
            tail = node;
        }
    }

    public void displayForward() {
        if (head == null) { System.out.println("No transaction history."); return; }
        Node<T> current = head;
        while (current != null) {
            System.out.println(current.data);
            current = current.next;
        }
    }

    public void displayBackward() {
        if (tail == null) { System.out.println("No transaction history."); return; }
        Node<T> current = tail;
        while (current != null) {
            System.out.println(current.data);
            current = current.previous;
        }
    }
}
