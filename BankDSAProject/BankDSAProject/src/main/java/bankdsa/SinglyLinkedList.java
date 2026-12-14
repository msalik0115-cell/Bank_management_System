package bankdsa;

// DSA 2: Singly Linked List. Used to display/store an account snapshot.
public class SinglyLinkedList<T> {
    private static class Node<T> {
        T data;
        Node<T> next;
        Node(T data) { this.data = data; }
    }

    private Node<T> head;
    private int size;

    public void add(T value) {
        Node<T> node = new Node<>(value);
        if (head == null) head = node;
        else {
            Node<T> current = head;
            while (current.next != null) current = current.next;
            current.next = node;
        }
        size++;
    }

    public void display() {
        if (head == null) {
            System.out.println("No records in linked list.");
            return;
        }
        Node<T> current = head;
        while (current != null) {
            System.out.println(current.data);
            current = current.next;
        }
    }

    public Object[] toArray() {
        Object[] array = new Object[size];
        Node<T> current = head;
        int index = 0;
        while (current != null) {
            array[index++] = current.data;
            current = current.next;
        }
        return array;
    }

    public int size() { return size; }
}
