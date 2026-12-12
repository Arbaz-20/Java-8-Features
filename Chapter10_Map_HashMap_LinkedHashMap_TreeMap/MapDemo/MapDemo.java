import java.util.*;

public class MapDemo {
    public static void main(String[] args) {
        Map<Integer, String> roll = new HashMap<>();
        roll.put(101, "Arjun");
        roll.put(102, "Divya");
        roll.put(103, "Farhan");
        roll.put(101, "Arjun S");   // same key: value replaced

        System.out.println("Map          : " + roll);
        System.out.println("Get 102      : " + roll.get(102));
        System.out.println("Has key 104? : " + roll.containsKey(104));
        System.out.println("Keys         : " + roll.keySet());
        System.out.println("Values       : " + roll.values());

        // Classic iteration with entrySet()
        for (Map.Entry<Integer, String> e : roll.entrySet()) {
            System.out.println(e.getKey() + " -> " + e.getValue());
        }
    }
}
