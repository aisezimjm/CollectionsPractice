import java.util.ArrayDeque;

public class DequeOfferFirstLastExample {

    public static void main(String[] args) {

        ArrayDeque<String> deque = new ArrayDeque<>();

        deque.offer("Middle");
        deque.offerFirst("First");
        deque.offerLast("Last");

        System.out.println("Deque after offerFirst and offerLast: " + deque);
    }
}
