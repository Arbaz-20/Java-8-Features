import java.util.*;
import java.util.stream.*;

public class TerminalOps {
    public static void main(String[] args) {
        List<Integer> nums = Arrays.asList(4, 9, 2, 7, 5, 9);

        System.out.println("count     : " + nums.stream().count());
        System.out.println("min       : "
            + nums.stream().min(Integer::compare).get());
        System.out.println("max       : "
            + nums.stream().max(Integer::compare).get());

        // reduce: combine all elements into one value
        int sum = nums.stream().reduce(0, (a, b) -> a + b);
        System.out.println("sum       : " + sum);

        System.out.println("any > 8   : "
            + nums.stream().anyMatch(n -> n > 8));
        System.out.println("all > 0   : "
            + nums.stream().allMatch(n -> n > 0));
        System.out.println("none < 0  : "
            + nums.stream().noneMatch(n -> n < 0));

        System.out.println("findFirst : " + nums.stream()
            .filter(n -> n > 5).findFirst().get());

        Object[] arr = nums.stream().distinct().toArray();
        System.out.println("toArray   : " + Arrays.toString(arr));
    }
}
