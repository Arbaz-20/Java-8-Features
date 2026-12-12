import java.util.*;
import java.util.stream.*;

public class GroupingDemo {
    static class Student {
        String name, city;
        int marks;
        Student(String n, String c, int m) {
            name = n; city = c; marks = m;
        }
        String getName() { return name; }
        String getCity() { return city; }
        int getMarks()   { return marks; }
        public String toString() { return name; }
    }

    public static void main(String[] args) {
        List<Student> list = Arrays.asList(
            new Student("Amit", "Pune", 82),
            new Student("Bina", "Delhi", 45),
            new Student("Chetan", "Pune", 67),
            new Student("Diya", "Delhi", 91),
            new Student("Eshan", "Goa", 38));

        // 1. Group students by city
        Map<String, List<Student>> byCity = list.stream()
            .collect(Collectors.groupingBy(Student::getCity));
        System.out.println("By city   : " + byCity);

        // 2. Count students per city
        Map<String, Long> count = list.stream()
            .collect(Collectors.groupingBy(Student::getCity,
                                           Collectors.counting()));
        System.out.println("Count     : " + count);

        // 3. Average marks per city
        Map<String, Double> avg = list.stream()
            .collect(Collectors.groupingBy(Student::getCity,
                Collectors.averagingInt(Student::getMarks)));
        System.out.println("Average   : " + avg);

        // 4. Split into pass (true) and fail (false)
        Map<Boolean, List<Student>> result = list.stream()
            .collect(Collectors.partitioningBy(
                s -> s.getMarks() >= 40));
        System.out.println("Pass/Fail : " + result);
    }
}
