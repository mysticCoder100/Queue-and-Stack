public class ConvertToPostfix {
    private final String input;
    private final StackX operatorStack;
    private String output = "";

    public ConvertToPostfix(String in) {
        input = in;
        operatorStack = new StackX(input.length());
    }

    public String convert() {
        for (int i = 0; i < input.length(); i++) {
            char item = input.charAt(i);
            
            switch (item) {
                case '(':
                    operatorStack.push(item);
                    break;
                case ')':
                    performOperationOnBracket();
                    break;
                case '+':
                case '-':
                    performOperationOnOperator(item, 1);
                    break;
                case '*':
                case '/':
                    performOperationOnOperator(item, 2);
                    break;
                default:
                    output += item;
                    break;
            }
        }
        while (!operatorStack.isEmpty()) {
            output += operatorStack.pop();
        }

        return output;
    }

    private void performOperationOnOperator(char newOperator, int precedence) {
        while (!operatorStack.isEmpty()) {
            char topOperator = operatorStack.pop();
            if (topOperator == '(') {
                operatorStack.push(topOperator);
                break;
            } else {
                int topOperatorPrecedence;
                if (topOperator == '+' || topOperator == '-')
                    topOperatorPrecedence = 1;
                else
                    topOperatorPrecedence = 2;

                if (topOperatorPrecedence < precedence) {
                    operatorStack.push(topOperator);
                    break;
                } else
                    output += topOperator;
            }
        }
        operatorStack.push(newOperator);
    }

    private void performOperationOnBracket() {
        while (!operatorStack.isEmpty()) {
            char topOperator = operatorStack.pop();
            if (topOperator == '(')
                break;
            else
                output += topOperator;
        }
    }
}
