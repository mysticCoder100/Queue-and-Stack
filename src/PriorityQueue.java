public class PriorityQueue {
    private final int maxSize;
    private final long[] a;
    private int nItems;

    public PriorityQueue(int maxSize) {
        this.maxSize = maxSize;
        a = new long[maxSize];
        nItems = 0;
    }

    public void insert(long item) throws Exception {
        if (this.isFull())
            throw new Exception("Queue is full ");
        int j;

        if (nItems == 0) {
            a[nItems++] = item;
        } else {
            for (j = nItems - 1; j >= 0; j--) {
                if (item > a[j])
                    a[j + 1] = a[j];
                else
                    break;
            }
            a[j + 1] = item;
            nItems++;
        }
    }

    public long remove() throws Exception {
        if (this.isEmpty())
            throw new Exception("Queue is empty ");
        return a[--nItems];
    }

    public long peekMin() throws Exception {
        if (this.isEmpty())
            throw new Exception("Queue is empty ");
        return a[nItems - 1];
    }

    public boolean isEmpty() {
        return nItems == 0;
    }

    public boolean isFull() {
        return nItems == maxSize;
    }
}
