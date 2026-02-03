import java.util.ArrayDeque;

public class DequePeekFirstLastExample {

    public static void main(String[] args) {

        ArrayDeque<Integer> deque = new ArrayDeque<>();

        deque.offer(10);
        deque.offer(20);
        deque.offer(30);

        Integer first = deque.peekFirst();
        Integer last = deque.peekLast();

        System.out.println("First element: " + first);
        System.out.println("Last element: " + last);
        System.out.println("Deque after peek: " + deque);
    }
}
