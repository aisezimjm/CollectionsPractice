import java.util.HashSet;

public class RemoveElements {

    public static void main(String[] args) {

        HashSet<String> names = new HashSet<>();

        names.add("Alice");
        names.add("Bob");
        names.add("Charlie");
        names.add("David");
        names.add("Emma");

        System.out.println("Before removal: " + names);

        boolean removed = names.remove("Charlie");

        System.out.println("Was Charlie removed? " + removed);
        System.out.println("After removal: " + names);
    }
}
