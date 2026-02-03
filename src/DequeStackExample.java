import java.util.ArrayDeque;

public class DequeStackExample {

    public static void main(String[] args) {

        ArrayDeque<Integer> stack = new ArrayDeque<>();

        stack.push(1);
        stack.push(2);
        stack.push(3);

        System.out.println("Stack after push: " + stack);

        int removed = stack.pop();

        System.out.println("Popped element: " + removed);
        System.out.println("Stack after pop: " + stack);
    }
}
