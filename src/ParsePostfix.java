public class ParsePostfix {
    private final String input;
    private final Stack operandStack;

    public ParsePostfix(String in) {
        input = in;
        operandStack = new Stack(input.length());
    }

    public long parse() {
        long answer = 0, num1, num2;

        for (int j = 0; j < input.length(); j++) {
            char currentItem = input.charAt(j);
            if (currentItem >= '0' && currentItem <= '9')
                operandStack.push((long) currentItem - '0');
            else {
                num2 = operandStack.pop();
                num1 = operandStack.pop();
                answer = switch (currentItem) {
                    case '+' -> num1 + num2;
                    case '-' -> num1 - num2;
                    case '/' -> num1 / num2;
                    case '*' -> num1 * num2;
                    default -> 0;
                };
                operandStack.push(answer);
            }
        }

        return answer;
    }
}
