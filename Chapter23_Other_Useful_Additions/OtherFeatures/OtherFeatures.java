import java.util.*;

public class OtherFeatures {
    public static void main(String[] args) {
        // String.join
        String csv = String.join(",", "Java", "Spring", "SQL");
        System.out.println("join     : " + csv);

        // StringJoiner with prefix and suffix
        StringJoiner sj = new StringJoiner(" | ", "{ ", " }");
        sj.add("Mon").add("Tue").add("Wed");
        System.out.println("joiner   : " + sj);

        // Base64 encode / decode
        String encoded = Base64.getEncoder()
                               .encodeToString("Java8".getBytes());
        String decoded =
            new String(Base64.getDecoder().decode(encoded));
        System.out.println("encoded  : " + encoded);
        System.out.println("decoded  : " + decoded);

        // Arrays.parallelSort
        int[] data = {9, 3, 7, 1, 5};
        Arrays.parallelSort(data);
        System.out.println("sorted   : " + Arrays.toString(data));

        // Math.addExact detects overflow
        try {
            Math.addExact(Integer.MAX_VALUE, 1);
        } catch (ArithmeticException e) {
            System.out.println("addExact : " + e.getMessage());
        }
    }
}
