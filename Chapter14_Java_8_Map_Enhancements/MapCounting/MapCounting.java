import java.util.*;

public class MapCounting {
    public static void main(String[] args) {
        // merge: the easiest way to count things
        String text = "to be or not to be";
        Map<String, Integer> count = new TreeMap<>();
        for (String w : text.split(" ")) {
            count.merge(w, 1, Integer::sum);
        }
        System.out.println("Word count: " + count);

        // computeIfAbsent: group values into lists
        List<String> names =
            Arrays.asList("Anu", "Bala", "Arun", "Bhim", "Chetan");
        Map<Character, List<String>> byLetter = new TreeMap<>();
        for (String name : names) {
            byLetter.computeIfAbsent(name.charAt(0),
                    k -> new ArrayList<>()).add(name);
        }
        System.out.println("By letter : " + byLetter);
    }
}
