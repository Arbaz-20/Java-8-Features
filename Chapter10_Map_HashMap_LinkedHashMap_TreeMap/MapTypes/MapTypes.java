import java.util.*;

public class MapTypes {
    public static void main(String[] args) {
        Map<String, Integer> hash   = new HashMap<>();
        Map<String, Integer> linked = new LinkedHashMap<>();
        Map<String, Integer> tree   = new TreeMap<>();

        List<Map<String, Integer>> all =
            Arrays.asList(hash, linked, tree);
        for (Map<String, Integer> m : all) {
            m.put("Banana", 40);
            m.put("Apple", 120);
            m.put("Cherry", 300);
        }
        System.out.println("HashMap       : " + hash);
        System.out.println("LinkedHashMap : " + linked);
        System.out.println("TreeMap       : " + tree);
    }
}
