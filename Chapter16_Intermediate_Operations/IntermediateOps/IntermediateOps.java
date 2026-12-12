import java.util.*;
import java.util.stream.*;

public class IntermediateOps {
    public static void main(String[] args) {
        List<String> words = Arrays.asList(
            "java", "stream", "lambda", "java", "map", "filter");

        System.out.println("filter     : " + words.stream()
            .filter(w -> w.length() > 4)
            .collect(Collectors.toList()));

        System.out.println("map        : " + words.stream()
            .map(String::length)
            .collect(Collectors.toList()));

        System.out.println("distinct   : " + words.stream()
            .distinct()
            .collect(Collectors.toList()));

        System.out.println("sorted     : " + words.stream()
            .distinct().sorted()
            .collect(Collectors.toList()));

        System.out.println("by length  : " + words.stream()
            .distinct()
            .sorted(Comparator.comparing(String::length))
            .collect(Collectors.toList()));

        System.out.println("skip/limit : " + words.stream()
            .skip(1).limit(3)
            .collect(Collectors.toList()));
    }
}
