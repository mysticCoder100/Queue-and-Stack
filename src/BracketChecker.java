public class BracketChecker {
    private final String input;

    public BracketChecker(String in) {
        input = in;
    }

    public void check() {
        int length = input.length();
        int position = 0;
        StackX stack = new StackX(length);

        while (position < length) {

            char ch = input.charAt(position);

            switch (ch) {
                case '{':
                case '(':
                case '[':
                    stack.push(ch);
                    break;
                case '}':
                case ']':
                case ')':
                    if (!stack.isEmpty()) {
                        char stackTop = stack.pop();
                        if (ch == '}' && stackTop != '{' ||
                                ch == ']' && stackTop != '[' ||
                                ch == ')' && stackTop != '('
                        ) {
                            System.out.println("Error: " + ch + " at " + position);
                        }
                    } else {
                        System.out.println("Error: " + ch + " at " + position);
                    }
                    break;
            }

            ++position;
        }

        if (!stack.isEmpty()) {
            System.out.println("Error: missing right delimiter");
        }

    }
}
