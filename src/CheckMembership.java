import java.util.HashSet;

public class CheckMembership {

    public static boolean isAllowed(HashSet<String> users, String name) {
        return users.contains(name);
    }

    public static void main(String[] args) {

        HashSet<String> users = new HashSet<>();
        users.add("Alice");
        users.add("Bob");

        System.out.println("Is Alice allowed? " + isAllowed(users, "Alice"));
        System.out.println("Is Tom allowed? " + isAllowed(users, "Tom"));
    }
}
