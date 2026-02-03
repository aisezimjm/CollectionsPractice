import java.util.HashSet;

public class BulkAdd {

    public static void main(String[] args) {

        HashSet<Integer> set1 = new HashSet<>();
        set1.add(1);
        set1.add(2);

        HashSet<Integer> set2 = new HashSet<>();
        set2.add(3);
        set2.add(4);

        System.out.println("Before addAll: " + set1);

        set1.addAll(set2);

        System.out.println("After addAll: " + set1);
    }
}
