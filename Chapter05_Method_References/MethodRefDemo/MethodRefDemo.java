import java.util.*;
import java.util.function.*;

public class MethodRefDemo {

    static boolean isAdult(int age) { return age >= 18; }

    public static void main(String[] args) {
        // 1. Static method reference
        Predicate<Integer> adult = MethodRefDemo::isAdult;
        System.out.println("Is 20 adult? " + adult.test(20));

        // 2. Instance method of a particular object
        List<String> fruits = Arrays.asList("Mango", "Apple");
        fruits.forEach(System.out::println);

        // 3. Instance method of an arbitrary object
        Function<String, String> upper = String::toUpperCase;
        System.out.println(upper.apply("method reference"));

        Comparator<String> byIgnoreCase =
            String::compareToIgnoreCase;
        System.out.println(byIgnoreCase.compare("java", "JAVA"));

        // 4. Constructor reference
        Supplier<List<String>> maker = ArrayList::new;
        List<String> list = maker.get();
        list.add("made by ArrayList::new");
        System.out.println(list);
    }
}
