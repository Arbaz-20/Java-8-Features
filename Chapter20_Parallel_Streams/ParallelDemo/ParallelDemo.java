import java.util.stream.*;

public class ParallelDemo {
    public static void main(String[] args) {
        long n = 50_000_000L;

        long t1 = System.currentTimeMillis();
        long s1 = LongStream.rangeClosed(1, n).sum();
        long t2 = System.currentTimeMillis();
        long s2 = LongStream.rangeClosed(1, n).parallel().sum();
        long t3 = System.currentTimeMillis();

        System.out.println("Sequential sum = " + s1
            + " (" + (t2 - t1) + " ms)");
        System.out.println("Parallel sum   = " + s2
            + " (" + (t3 - t2) + " ms)");

        // forEach on a parallel stream: order NOT guaranteed
        IntStream.rangeClosed(1, 8).parallel()
                 .forEach(i -> System.out.print(i + " "));
        System.out.println(" <- forEach");

        // forEachOrdered keeps the original order
        IntStream.rangeClosed(1, 8).parallel()
                 .forEachOrdered(i -> System.out.print(i + " "));
        System.out.println(" <- forEachOrdered");
    }
}
