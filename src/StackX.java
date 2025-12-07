public class StackX {
    private final char[] a;
    private final int maxSize;
    private int top;

    public StackX(int size) {
        maxSize = size;
        top = -1;
        a = new char[size];
    }

    public void push(char item) {
        a[++top] = item;
    }

    public char pop() {
        return a[top--];
    }

    public char peek() {
        return a[top];
    }

    public boolean isEmpty() {
        return top == -1;
    }

    public boolean isFull() {
        return top == maxSize - 1;
    }

    public void display() {
        for (int i = 0; i < top; i++) {
            System.out.print(a[i] + " ");
        }
        System.out.println();
    }
}
