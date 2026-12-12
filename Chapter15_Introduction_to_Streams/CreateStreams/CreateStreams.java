import java.util.*;
import java.util.stream.*;

public class CreateStreams {
    public static void main(String[] args) {
        // 1. From a collection
        Arrays.asList("a", "b", "c").stream()
              .forEach(s -> System.out.print(s + " "));
        System.out.println();

        // 2. From an array
        int[] arr = {3, 6, 9};
        System.out.println("Sum: " + Arrays.stream(arr).sum());

        // 3. From values with Stream.of
        Stream.of("Red", "Green", "Blue")
              .forEach(s -> System.out.print(s + " "));
        System.out.println();

        // 4. Infinite stream with iterate, cut by limit
        Stream.iterate(1, n -> n * 2).limit(8)
              .forEach(n -> System.out.print(n + " "));
        System.out.println();

        // 5. Stream.generate
        Stream.generate(() -> "Hi").limit(3)
              .forEach(s -> System.out.print(s + " "));
        System.out.println();
    }
}
