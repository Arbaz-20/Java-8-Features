import java.util.function.*;

public class BuiltInFI {
    public static void main(String[] args) {
        Predicate<Integer> isEven = n -> n % 2 == 0;
        System.out.println("Is 10 even? " + isEven.test(10));

        Function<String, Integer> length = s -> s.length();
        System.out.println("Length = " + length.apply("Lambda"));

        Consumer<String> greet =
            s -> System.out.println("Welcome, " + s);
        greet.accept("Priya");

        Supplier<String> defaultUser = () -> "Guest";
        System.out.println("User = " + defaultUser.get());

        BiFunction<Integer, Integer, Integer> max =
            (a, b) -> Math.max(a, b);
        System.out.println("Max(4, 9) = " + max.apply(4, 9));

        UnaryOperator<String> shout = s -> s.toUpperCase() + "!";
        System.out.println(shout.apply("java"));

        BinaryOperator<Integer> multiply = (a, b) -> a * b;
        System.out.println("6 x 7 = " + multiply.apply(6, 7));
    }
}
