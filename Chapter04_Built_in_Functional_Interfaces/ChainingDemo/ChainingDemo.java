import java.util.function.*;

public class ChainingDemo {
    public static void main(String[] args) {
        Predicate<Integer> positive = n -> n > 0;
        Predicate<Integer> even     = n -> n % 2 == 0;

        Predicate<Integer> posAndEven = positive.and(even);
        Predicate<Integer> posOrEven  = positive.or(even);
        Predicate<Integer> odd        = even.negate();

        System.out.println("8 pos and even?  " + posAndEven.test(8));
        System.out.println("-8 pos and even? " + posAndEven.test(-8));
        System.out.println("-8 pos or even?  " + posOrEven.test(-8));
        System.out.println("7 odd?           " + odd.test(7));

        Function<Integer, Integer> doubleIt = x -> x * 2;
        Function<Integer, Integer> addTen   = x -> x + 10;

        // andThen: first doubleIt, then addTen  -> (5*2)+10
        System.out.println(doubleIt.andThen(addTen).apply(5));
        // compose: first addTen, then doubleIt  -> (5+10)*2
        System.out.println(doubleIt.compose(addTen).apply(5));
    }
}
