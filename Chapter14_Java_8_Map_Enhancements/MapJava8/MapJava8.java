import java.util.*;

public class MapJava8 {
    public static void main(String[] args) {
        Map<String, Integer> marks = new TreeMap<>();
        marks.put("Ali", 80);

        // getOrDefault: no null checks needed
        System.out.println("Ben: " + marks.getOrDefault("Ben", 0));

        // putIfAbsent: only adds when the key is missing
        marks.putIfAbsent("Ali", 99);   // ignored
        marks.putIfAbsent("Ben", 70);   // added
        System.out.println(marks);

        // computeIfPresent: update an existing value
        marks.computeIfPresent("Ali", (k, v) -> v + 5);
        System.out.println(marks);

        // replaceAll: change every value
        marks.replaceAll((k, v) -> v >= 75 ? 100 : v);
        System.out.println(marks);
    }
}
