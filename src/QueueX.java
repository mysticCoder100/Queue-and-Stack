public class QueueX {
    private final long[] a;
    private final int maxSize;
    private int front;
    private int rear;

    public QueueX(int maxSize) {
        this.maxSize = maxSize + 1;
        front = 0;
        rear = -1;
        a = new long[this.maxSize];
    }

    public void enqueue(long item) throws Exception {
        if (this.isFull())
            throw new Exception("Queue is full ");

        if (rear == maxSize - 1)
            rear = -1;
        a[++rear] = item;
    }

    public long dequeue() throws Exception {
        if (this.isEmpty())
            throw new Exception("Queue is empty ");

        long temp = a[front++];
        if (front == maxSize)
            front = 0;
        return temp;
    }

    public boolean isEmpty() {
        return front == (rear + 1) % maxSize;
    }

    public boolean isFull() {
        return front == (rear + 2) % maxSize;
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

        if (this.isEmpty())
            throw new Exception("Queue is Empty");

        for (int i = 0; i < size; i++) {
            System.out.print(a[currentFront] + " ");
            currentFront = ++currentFront % a.length;
        }
        System.out.println();
    }
}
