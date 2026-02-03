import java.util.ArrayDeque;

public class ReverseDequeExample {

    public static void main(String[] args) {

        ArrayDeque<Integer> deque = new ArrayDeque<>();

        deque.offer(1);
        deque.offer(2);
        deque.offer(3);
        deque.offer(4);

        System.out.println("Original deque: " + deque);

        ArrayDeque<Integer> reversed = new ArrayDeque<>();

        while (!deque.isEmpty()) {
            reversed.push(deque.poll());
        }

        System.out.println("Reversed deque: " + reversed);
    }
}

