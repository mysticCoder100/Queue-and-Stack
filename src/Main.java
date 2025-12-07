import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Main {

    public static void main(String[] args) throws IOException, Exception {
//        stackApp();
//        reverseApp();
//        bracketApp();
//        queueApp();
        priorityQueueApp();
//        infixToPrefixApp();
    }

    public static void stackApp() {
        Stack myStack = new Stack(10);

        myStack.push(10);
        myStack.push(12);
        myStack.push(6);
        myStack.push(4);

        while (!myStack.isEmpty()) {
            System.out.print(myStack.pop() + " ");
        }
        System.out.println();
    }

    public static void priorityQueueApp() throws Exception {
        PriorityQueue pQ = new PriorityQueue(5);
        pQ.insert(30);
        pQ.insert(50);
        pQ.insert(10);
        pQ.insert(40);
        pQ.insert(20);

        while (!pQ.isEmpty()) {
            System.out.print(pQ.remove());
            System.out.print(" ");
        }
        System.out.println();
    }

    public static void reverseApp() throws IOException {
        String input, result;
        while (true) {
            System.out.print("Enter a number: ");
            System.out.flush();
            input = readString();
            if (input.isEmpty())
                break;
            Reverser reverse = new Reverser(input);
            result = reverse.doRev();
            System.out.println("Reversed: " + result);
        }
    }

    public static void infixToPrefixApp() throws IOException {
        String input, result;
        while (true) {
            System.out.print("Enter a number: ");
            System.out.flush();
            input = readString();
            if (input.isEmpty())
                break;

            ConvertToPostfix convertToPrefix = new ConvertToPostfix(input);
            result = convertToPrefix.convert();
            ParsePostfix parse = new ParsePostfix(result);
            long calculation = parse.parse();
            System.out.println("Postfix: " + result);
            System.out.println("Calculation: " + calculation);
        }
    }

    public static void queueApp() throws Exception {
        Queue theQueue = new Queue(5);

        theQueue.enqueue(10);
        theQueue.enqueue(20);
        theQueue.enqueue(30);
        theQueue.enqueue(40);

        theQueue.dequeue();
        theQueue.dequeue();
        theQueue.dequeue();

        theQueue.enqueue(50);
        theQueue.enqueue(60);
        theQueue.enqueue(70);
        theQueue.enqueue(80);

        while (!theQueue.isEmpty()) {
            long r = theQueue.dequeue();
            System.out.print(r);
            System.out.print(" ");
        }
        System.out.println();
    }

    public static void bracketApp() throws IOException {
        String input;
        while (true) {
            System.out.print("Enter string containing delimiters: ");
            System.out.flush();
            input = readString();
            if (input.isEmpty())
                break;
            BracketChecker brCheck = new BracketChecker(input);
            brCheck.check();
        }
    }

    public static String readString() throws IOException {
        InputStreamReader isr = new InputStreamReader(System.in);
        BufferedReader br = new BufferedReader(isr);
        return br.readLine();
    }
}