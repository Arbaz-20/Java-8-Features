import java.util.*;

class Student implements Comparable<Student> {
    String name;
    int marks;

    Student(String name, int marks) {
        this.name = name;
        this.marks = marks;
    }

    @Override
    public int compareTo(Student other) {  // natural order
        return Integer.compare(this.marks, other.marks);
    }

    @Override
    public String toString() { return name + "(" + marks + ")"; }
}

public class ComparableDemo {
    public static void main(String[] args) {
        List<Student> list = new ArrayList<>(Arrays.asList(
            new Student("Kavya", 88),
            new Student("Arun", 72),
            new Student("Neha", 95)));

        Collections.sort(list);            // uses compareTo
        System.out.println(list);
    }
}
