import java.util.*;
import java.util.stream.*;

public class CollectorsBasic {
    public static void main(String[] args) {
        List<String> names = Arrays.asList(
            "Ravi", "Anita", "Suresh", "Anita", "Zara");

        List<String> list = names.stream()
            .collect(Collectors.toList());
        Set<String> set = names.stream()
            .collect(Collectors.toCollection(TreeSet::new));
        String joined = names.stream().distinct()
            .collect(Collectors.joining(", ", "[", "]"));
        Map<String, Integer> nameLength = names.stream()
            .distinct()
            .collect(Collectors.toMap(n -> n, String::length));
        long count = names.stream()
            .collect(Collectors.counting());

        System.out.println("toList   : " + list);
        System.out.println("toSet    : " + set);
        System.out.println("joining  : " + joined);
        System.out.println("toMap    : " + nameLength);
        System.out.println("counting : " + count);
    }
}
