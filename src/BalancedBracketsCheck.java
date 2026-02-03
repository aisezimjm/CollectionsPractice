import java.util.ArrayDeque;

public class BalancedBracketsCheck {

    public static void main(String[] args) {

        String input = "{[()]}";

        ArrayDeque<Character> stack = new ArrayDeque<>();

        boolean isBalanced = true;

        for (char ch : input.toCharArray()) {

            if (ch == '(' || ch == '{' || ch == '[') {
                stack.push(ch);
            } else {
                if (stack.isEmpty()) {
                    isBalanced = false;
                    break;
                }

                char top = stack.pop();

                if ((ch == ')' && top != '(') ||
                        (ch == '}' && top != '{') ||
                        (ch == ']' && top != '[')) {
                    isBalanced = false;
                    break;
                }
            }
        }

        if (!stack.isEmpty()) {
            isBalanced = false;
        }

        System.out.println("Is balanced: " + isBalanced);
    }
}
