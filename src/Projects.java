public class Projects {
    public static void main(String[] args) throws Exception {
//        fourDotOne();
//        fourDotTwo();
        fourDotFour();
    }

    public static void fourDotOne() throws Exception {
        QueueX testQueue = new QueueX(5);

        testQueue.enqueue(40);
        testQueue.enqueue(10);
        testQueue.enqueue(20);
        testQueue.enqueue(30);

        testQueue.dequeue();
        testQueue.dequeue();
        testQueue.dequeue();

        testQueue.enqueue(50);
        testQueue.enqueue(60);
        testQueue.enqueue(70);
        testQueue.enqueue(80);

        testQueue.display();

    }

    public static void fourDotTwo() throws Exception {
        Deque testQueue = new Deque(5);

//        testQueue.insertLeft(10);
//        testQueue.insertLeft(20);
//        testQueue.insertLeft(30);
//        testQueue.insertLeft(40);

        testQueue.display();

    }

    public static void fourDotFour() throws Exception {
        PriorityQueueFastInsertion queue = new PriorityQueueFastInsertion(5);

        queue.insert(10);
        queue.insert(5);
        queue.insert(50);
        queue.insert(3);

        queue.display();

    }
}
