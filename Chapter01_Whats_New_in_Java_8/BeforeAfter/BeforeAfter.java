import java.util.*;

public class BeforeAfter {
    public static void main(String[] args) {
        List<String> names = new ArrayList<>(
            Arrays.asList("Ravi", "Anu", "Kiran", "Bob"));

        // Before Java 8: anonymous inner class
        Collections.sort(names, new Comparator<String>() {
            @Override
            public int compare(String a, String b) {
                return a.length() - b.length();
            }
        });
        System.out.println("Old way : " + names);

        // Java 8: lambda expression (longest first)
        names.sort((a, b) -> b.length() - a.length());
        System.out.println("Lambda  : " + names);

        // Java 8: stream pipeline
        names.stream()
             .filter(n -> n.length() > 3)
             .map(String::toUpperCase)
             .forEach(System.out::println);
    }
}
