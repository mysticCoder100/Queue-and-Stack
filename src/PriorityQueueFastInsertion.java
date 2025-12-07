public class PriorityQueueFastInsertion {
    private final int maxSize;
    private final long[] a;
    private int nItems;

    public PriorityQueueFastInsertion(int maxSize) {
        this.maxSize = maxSize;
        a = new long[maxSize];
        nItems = 0;
    }


    public void insert(long item) throws Exception {
        if (this.isFull())
            throw new Exception("Queue is full ");
        a[nItems++] = item;
    }

    public long remove() throws Exception {
        if (this.isEmpty())
            throw new Exception("Queue is empty ");
        if (nItems == 1) {
            --nItems;
            return a[0];
        }
        int priorityKey = 0;

        for (int j = 1; j < nItems; j++) {
            if (a[j] > a[priorityKey])
                priorityKey = j;
        }
        long priority = a[priorityKey];
        for (int j = priorityKey + 1; j < nItems; j++) {
            a[j - 1] = a[j];
        }
        nItems--;
        return priority;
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

    public void display() throws Exception {
        while (!isEmpty()) {
            System.out.print(remove() + " ");
        }
        System.out.println();
    }
}
