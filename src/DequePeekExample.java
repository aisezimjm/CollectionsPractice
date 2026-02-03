import java.util.ArrayDeque;

public class DequePeekExample {

    public static void main(String[] args) {

        ArrayDeque<String> deque = new ArrayDeque<>();

        deque.offer("First");
        deque.offer("Second");
        deque.offer("Third");

        String firstElement = deque.peek();

        System.out.println("First element (peek): " + firstElement);
        System.out.println("Deque after peek: " + deque);
    }
}
