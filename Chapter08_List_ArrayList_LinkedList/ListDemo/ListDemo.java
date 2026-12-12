import java.util.*;

public class ListDemo {
    public static void main(String[] args) {
        List<String> students = new ArrayList<>();
        students.add("Asha");
        students.add("Rahul");
        students.add("Meena");
        students.add(1, "Zoya");          // insert at index 1
        System.out.println("All        : " + students);

        System.out.println("Index 2    : " + students.get(2));
        students.set(0, "Asha K");         // replace
        students.remove("Meena");          // remove by value
        System.out.println("Updated    : " + students);
        System.out.println("Size       : " + students.size());
        System.out.println("Has Rahul? : "
            + students.contains("Rahul"));

        // Java 8 additions on List
        students.replaceAll(String::toUpperCase);
        students.removeIf(s -> s.startsWith("Z"));
        students.sort(Comparator.naturalOrder());
        System.out.println("Java 8     : " + students);
    }
}
