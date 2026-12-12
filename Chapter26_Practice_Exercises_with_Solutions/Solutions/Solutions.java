import java.util.*;
import java.util.stream.*;

public class Solutions {
    public static void main(String[] args) {
        List<Integer> nums  = Arrays.asList(3, 7, 9, 12, 7, 15, 4);
        List<String>  names = Arrays.asList("asha", "vikram", "joy");
        String sentence = "streams make java code expressive";
        String[] words  = sentence.split(" ");

        // Q1. Numbers divisible by 3
        System.out.println("Q1:  " + nums.stream()
            .filter(n -> n % 3 == 0)
            .collect(Collectors.toList()));

        // Q2. Upper case with a method reference
        System.out.println("Q2:  " + names.stream()
            .map(String::toUpperCase)
            .collect(Collectors.toList()));

        // Q3. Sum of squares of even numbers 1..10
        System.out.println("Q3:  " + IntStream.rangeClosed(1, 10)
            .filter(n -> n % 2 == 0)
            .map(n -> n * n)
            .sum());

        // Q4. Character frequency
        Map<Character, Integer> freq = new TreeMap<>();
        for (char c : "banana".toCharArray()) {
            freq.merge(c, 1, Integer::sum);
        }
        System.out.println("Q4:  " + freq);

        // Q5. Remove duplicates, sort descending
        System.out.println("Q5:  " + nums.stream()
            .distinct()
            .sorted(Comparator.reverseOrder())
            .collect(Collectors.toList()));

        // Q6. Second highest number
        System.out.println("Q6:  " + nums.stream()
            .distinct()
            .sorted(Comparator.reverseOrder())
            .skip(1)
            .findFirst()
            .orElse(-1));

        // Q7. Longest word
        System.out.println("Q7:  " + Arrays.stream(words)
            .max(Comparator.comparing(String::length))
            .orElse(""));

        // Q8. Group words by length
        System.out.println("Q8:  " + Arrays.stream(words)
            .collect(Collectors.groupingBy(String::length)));

        // Q9. Join with a separator, prefix and suffix
        System.out.println("Q9:  " + names.stream()
            .collect(Collectors.joining(" - ", "<", ">")));

        // Q10. anyMatch and allMatch
        System.out.println("Q10: any starts with j? " + names.stream()
            .anyMatch(s -> s.startsWith("j")));
        System.out.println("Q10: all non-empty?     " + names.stream()
            .allMatch(s -> !s.isEmpty()));
    }
}
