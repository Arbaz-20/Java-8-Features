import java.util.*;
import java.util.stream.*;

public class PrimitiveStreams {
    public static void main(String[] args) {
        // range excludes the end, rangeClosed includes it
        IntStream.range(1, 5)
                 .forEach(i -> System.out.print(i + " "));
        System.out.println("  <- range(1, 5)");
        IntStream.rangeClosed(1, 5)
                 .forEach(i -> System.out.print(i + " "));
        System.out.println("  <- rangeClosed(1, 5)");

        System.out.println("Sum 1..100 = "
            + IntStream.rangeClosed(1, 100).sum());

        // Multiplication table of 7
        IntStream.rangeClosed(1, 5)
                 .mapToObj(i -> "7 x " + i + " = " + (7 * i))
                 .forEach(System.out::println);

        // Statistics in one shot
        List<Integer> prices = Arrays.asList(250, 120, 499, 80);
        IntSummaryStatistics st = prices.stream()
                .mapToInt(Integer::intValue)
                .summaryStatistics();
        System.out.println("Min=" + st.getMin()
            + " Max=" + st.getMax()
            + " Avg=" + st.getAverage()
            + " Sum=" + st.getSum());

        // Factorial of 5 using reduce
        int fact = IntStream.rangeClosed(1, 5)
                            .reduce(1, (a, b) -> a * b);
        System.out.println("5! = " + fact);
    }
}
