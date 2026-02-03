import java.util.ArrayDeque;

public class DequeOfferExample {

    public static void main(String[] args) {

        ArrayDeque<Integer> deque = new ArrayDeque<>();

        deque.offer(1);
        deque.offer(2);
        deque.offer(3);

        System.out.println("Deque after offer: " + deque);
    }
}
