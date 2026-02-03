import java.util.HashSet;

public class ContainsAllExample {

    public static void main(String[] args) {

        HashSet<Integer> setA = new HashSet<>();
        setA.add(1);
        setA.add(2);
        setA.add(3);
        setA.add(4);

        HashSet<Integer> setB = new HashSet<>();
        setB.add(2);
        setB.add(3);

        boolean containsAll = setA.containsAll(setB);

        if (containsAll) {
            System.out.println("Set A contains all elements of Set B");
        } else {
            System.out.println("Set A does NOT contain all elements of Set B");
        }
    }
}
