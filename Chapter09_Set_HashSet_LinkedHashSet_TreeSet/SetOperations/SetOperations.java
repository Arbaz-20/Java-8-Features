import java.util.*;

public class SetOperations {
    public static void main(String[] args) {
        Set<Integer> a = new TreeSet<>(Arrays.asList(1, 2, 3, 4));
        Set<Integer> b = new TreeSet<>(Arrays.asList(3, 4, 5, 6));

        Set<Integer> union = new TreeSet<>(a);
        union.addAll(b);

        Set<Integer> common = new TreeSet<>(a);
        common.retainAll(b);

        Set<Integer> diff = new TreeSet<>(a);
        diff.removeAll(b);

        System.out.println("Union        : " + union);
        System.out.println("Intersection : " + common);
        System.out.println("A - B        : " + diff);
    }
}
