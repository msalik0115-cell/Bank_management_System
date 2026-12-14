package bankdsa;

// DSA 5: Circular Queue. Stores pending banking transactions.
public class CircularQueue<T> {
    private final Object[] items;
    private int front = 0, rear = -1, size = 0;

    public CircularQueue(int capacity) {
        if (capacity < 1) throw new IllegalArgumentException("Capacity must be positive.");
        items = new Object[capacity];
    }

    public boolean isEmpty() { return size == 0; }
    public boolean isFull() { return size == items.length; }

    public boolean enqueue(T value) {
        if (isFull()) return false;
        rear = (rear + 1) % items.length;
        items[rear] = value;
        size++;
        return true;
    }

    @SuppressWarnings("unchecked")
    public T dequeue() {
        if (isEmpty()) return null;
        T value = (T) items[front];
        items[front] = null;
        front = (front + 1) % items.length;
        size--;
        return value;
    }

    public int size() { return size; }
}
