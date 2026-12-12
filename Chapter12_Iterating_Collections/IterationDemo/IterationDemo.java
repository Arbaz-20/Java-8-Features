import java.util.*;

public class IterationDemo {
    public static void main(String[] args) {
        List<Integer> marks = new ArrayList<>(
            Arrays.asList(78, 35, 91, 22, 66));

        // 1. Classic for loop with index
        for (int i = 0; i < marks.size(); i++)
            System.out.print(marks.get(i) + " ");
        System.out.println();

        // 2. Enhanced for-each loop
        for (int m : marks) System.out.print(m + " ");
        System.out.println();

        // 3. Iterator: the safe way to remove while looping
        Iterator<Integer> it = marks.iterator();
        while (it.hasNext()) {
            if (it.next() < 40) it.remove();
        }
        System.out.println("Passed : " + marks);

        // 4. Java 8 forEach with a lambda (add 5 grace marks)
        marks.forEach(m -> System.out.print((m + 5) + " "));
        System.out.println();
    }
}
