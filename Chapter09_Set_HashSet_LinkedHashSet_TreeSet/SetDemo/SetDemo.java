import java.util.*;

public class SetDemo {
    public static void main(String[] args) {
        List<String> cities = Arrays.asList(
            "Pune", "Delhi", "Agra", "Pune", "Mumbai");

        Set<String> hash   = new HashSet<>(cities);
        Set<String> linked = new LinkedHashSet<>(cities);
        Set<String> tree   = new TreeSet<>(cities);

        System.out.println("HashSet       : " + hash);
        System.out.println("LinkedHashSet : " + linked);
        System.out.println("TreeSet       : " + tree);

        // add() returns false for a duplicate
        System.out.println("Add Delhi again? " + hash.add("Delhi"));
    }
}
