import java.util.stream.*;

public class LazyDemo {
    public static void main(String[] args) {
        Stream<String> s = Stream.of("one", "two", "three")
            .filter(w -> {
                System.out.println("  filter checks: " + w);
                return w.length() > 3;
            });

        System.out.println("Stream built, nothing filtered yet!");
        s.forEach(w -> System.out.println("  result: " + w));

        // s.forEach(...) again would throw IllegalStateException:
        // a stream can be used only once
    }
}
