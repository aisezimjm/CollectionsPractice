import java.util.ArrayDeque;

public class DequePollExample {

    public static void main(String[] args) {

        ArrayDeque<String> deque = new ArrayDeque<>();

        deque.offer("First");
        deque.offer("Second");
        deque.offer("Third");

        String removedElement = deque.poll();

        System.out.println("Removed element (poll): " + removedElement);
        System.out.println("Deque after poll: " + deque);
    }
}
