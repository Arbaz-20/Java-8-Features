import java.util.*;
import java.util.stream.*;

public class EmployeeAnalytics {

    static class Employee {
        private final String name, dept;
        private final double salary;
        private final int age;

        Employee(String name, String dept, double salary, int age) {
            this.name = name;
            this.dept = dept;
            this.salary = salary;
            this.age = age;
        }
        String getName()   { return name; }
        String getDept()   { return dept; }
        double getSalary() { return salary; }
        int getAge()       { return age; }
    }

    public static void main(String[] args) {
        List<Employee> emps = Arrays.asList(
            new Employee("Anil",   "IT",      72000, 29),
            new Employee("Bhavna", "HR",      48000, 34),
            new Employee("Chirag", "IT",      91000, 41),
            new Employee("Deepa",  "Finance", 66000, 26),
            new Employee("Eric",   "HR",      52000, 45),
            new Employee("Farah",  "Finance", 83000, 38),
            new Employee("Gita",   "IT",      59000, 31));

        // 1. Names of IT employees, sorted
        List<String> it = emps.stream()
            .filter(e -> e.getDept().equals("IT"))
            .map(Employee::getName)
            .sorted()
            .collect(Collectors.toList());
        System.out.println("1. IT team      : " + it);

        // 2. Highest paid employee
        emps.stream()
            .max(Comparator.comparing(Employee::getSalary))
            .ifPresent(e -> System.out.println(
                "2. Highest paid : " + e.getName()));

        // 3. Total salary bill
        double total = emps.stream()
            .mapToDouble(Employee::getSalary)
            .sum();
        System.out.println("3. Total salary : " + total);

        // 4. Average salary per department (sorted by dept)
        Map<String, Double> avg = emps.stream()
            .collect(Collectors.groupingBy(Employee::getDept,
                TreeMap::new,
                Collectors.averagingDouble(Employee::getSalary)));
        System.out.println("4. Avg by dept  : " + avg);

        // 5. Employees older than 35, names joined
        String seniors = emps.stream()
            .filter(e -> e.getAge() > 35)
            .map(Employee::getName)
            .collect(Collectors.joining(", "));
        System.out.println("5. Age above 35 : " + seniors);

        // 6. Top 3 salaries
        List<String> top3 = emps.stream()
            .sorted(Comparator.comparing(Employee::getSalary)
                              .reversed())
            .limit(3)
            .map(e -> e.getName() + "=" + (int) e.getSalary())
            .collect(Collectors.toList());
        System.out.println("6. Top 3        : " + top3);

        // 7. Department with the most employees
        String biggest = emps.stream()
            .collect(Collectors.groupingBy(Employee::getDept,
                                           Collectors.counting()))
            .entrySet().stream()
            .max(Map.Entry.comparingByValue())
            .map(Map.Entry::getKey)
            .orElse("none");
        System.out.println("7. Biggest dept : " + biggest);
    }
}
