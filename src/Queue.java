public class Queue {
    private final int maxSize;
    private final long[] a;
    private int front;
    private int rear;
    private int nItems;

    public Queue(int size) {
        maxSize = size;
        a = new long[size];
        front = 0;
        rear = -1;
        nItems = 0;
    }

    public void enqueue(long item) throws Exception {
        if (this.isFull())
            throw new Exception("Queue is full ");

        if (rear == maxSize - 1)
            rear = -1;
        a[++rear] = item;
        nItems++;
    }

    public long dequeue() throws Exception {
        if (this.isEmpty())
            throw new Exception("Queue is empty ");

        long temp = a[front++];
        if (front == maxSize)
            front = 0;
        nItems--;
        return temp;
    }

    public boolean isFull() {
        return nItems == maxSize;
    }

    public boolean isEmpty() {
        return nItems == 0;
    }

    public long peekFront() {
        return a[front];
    }
}
