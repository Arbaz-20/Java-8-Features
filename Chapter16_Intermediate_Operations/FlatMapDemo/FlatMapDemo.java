import java.util.*;
import java.util.stream.*;

public class FlatMapDemo {
    public static void main(String[] args) {
        List<List<String>> classes = Arrays.asList(
            Arrays.asList("Asha", "Bharat"),
            Arrays.asList("Chitra"),
            Arrays.asList("Dev", "Esha", "Farid"));

        // map would give Stream<List<String>>
        // flatMap gives one flat Stream<String>
        List<String> allStudents = classes.stream()
            .flatMap(List::stream)
            .collect(Collectors.toList());
        System.out.println(allStudents);

        // Split sentences into unique, sorted words
        List<String> lines = Arrays.asList(
            "I love Java", "Java loves me");
        Set<String> words = lines.stream()
            .flatMap(line -> Arrays.stream(line.split(" ")))
            .collect(Collectors.toCollection(TreeSet::new));
        System.out.println(words);
    }
}
