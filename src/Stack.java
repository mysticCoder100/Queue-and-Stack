public class Stack {
    private int top;
    private final long[] a;
    private final int maxSize;

    public Stack(int size) {
        maxSize = size;
        top = -1;
        a = new long[size];
    }

    public void push(long item) {
        a[++top] = item;
    }

    public long pop() {
        return a[top--];
    }

    public long peek() {
        return a[top];
    }

    public boolean isEmpty() {
        return top == -1;
    }

    public boolean isFull() {
        return top == maxSize -1;
    }
}
