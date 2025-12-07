public class Reverser {
    private final String input;
    private String output;

    public Reverser(String in) {
        input = in;
    }

    public String doRev() {

        int size = input.length();

        StackX stack = new StackX(size);

        for (int i = 0; i < size; i++) {
            stack.push(input.charAt(i));
        }

        output = "";
        while (!stack.isEmpty()) {
            char ch = stack.pop();
            output += ch;
        }

        return output;
    }
}
