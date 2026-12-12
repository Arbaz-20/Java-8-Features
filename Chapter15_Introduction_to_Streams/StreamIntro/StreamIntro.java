import java.util.*;
import java.util.stream.*;

public class StreamIntro {
    public static void main(String[] args) {
        List<Integer> nums = Arrays.asList(5, 12, 8, 21, 16, 3, 10);

        // Old way: loop + if + temporary list
        List<Integer> result1 = new ArrayList<>();
        for (int n : nums) {
            if (n % 2 == 0) result1.add(n * n);
        }
        System.out.println("Loop   : " + result1);

        // Stream way: describe WHAT you want
        List<Integer> result2 = nums.stream()
                                    .filter(n -> n % 2 == 0)
                                    .map(n -> n * n)
                                    .collect(Collectors.toList());
        System.out.println("Stream : " + result2);
        System.out.println("Source unchanged: " + nums);
    }
}
