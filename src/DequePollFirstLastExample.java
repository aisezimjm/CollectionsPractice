import java.util.ArrayDeque;

public class DequePollFirstLastExample {

    public static void main(String[] args) {

        ArrayDeque<String> deque = new ArrayDeque<>();

        deque.offer("First");
        deque.offer("Middle");
        deque.offer("Last");

        String removedFirst = deque.pollFirst();
        String removedLast = deque.pollLast();

        System.out.println("Removed first: " + removedFirst);
        System.out.println("Removed last: " + removedLast);
        System.out.println("Deque after removals: " + deque);
    }
}
