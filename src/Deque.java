public class Deque {
    private final int maxSize;
    private final long[] a;
    private int front, rear;

    public Deque(int maxSize) {
        this.maxSize = maxSize + 1;
        a = new long[this.maxSize];
        front = 0;
        rear = -1;
    }

    public boolean empty() {
        return (rear + 1) % maxSize == front;
    }

    public boolean full() {
        return (rear + 2) % maxSize == front;
    }

    public void insertRight(long item) throws Exception {
        if (full())
            throw new Exception("Queue is full");
        rear = (rear + 1) % maxSize;
        a[rear] = item;
    }

    public long removeLeft() throws Exception {
        if (empty())
            throw new Exception("Queue is empty");

        long temp = a[front];
        front = (front + 1) % maxSize;
        return temp;
    }

    public void insertLeft(long item) throws Exception {
        if (full())
            throw new Exception("Queue is full");

        front = (front - 1 + maxSize) % maxSize;
        a[front] = item;
    }

    public long removeRight() throws Exception {
        if (empty())
            throw new Exception("Queue is empty");

        long temp = a[rear];
        rear = (rear - 1 + maxSize) % maxSize;
        return temp;
    }

    public int size() {
        if (rear >= front)
            return rear - front + 1;
        else
            return (maxSize - front) + (rear + 1);
    }

    public void display() throws Exception {
        int size = size();
        int currentFront = front;

        if (this.empty())
            throw new Exception("Queue is Empty");

        for (int i = 0; i < size; i++) {
            System.out.print(a[currentFront] + " ");
            currentFront = ++currentFront % a.length;
        }
        System.out.println();
    }
}
