import java.util.*;

public class ComparatorDemo {
    static class Emp {
        String name, dept; int salary;
        Emp(String n, String d, int s) {
            name = n; dept = d; salary = s;
        }
        String getName() { return name; }
        String getDept() { return dept; }
        int getSalary()  { return salary; }
        public String toString() { return name + "-" + dept; }
    }

    public static void main(String[] args) {
        List<Emp> emps = new ArrayList<>(Arrays.asList(
            new Emp("Ravi", "IT", 50),
            new Emp("Sana", "HR", 42),
            new Emp("Amit", "IT", 65),
            new Emp("Bela", "HR", 45)));

        emps.sort(Comparator.comparing(Emp::getName));
        System.out.println("By name     : " + emps);

        emps.sort(Comparator.comparing(Emp::getSalary)
                            .reversed());
        System.out.println("Salary desc : " + emps);

        emps.sort(Comparator.comparing(Emp::getDept)
                            .thenComparing(Emp::getName));
        System.out.println("Dept, name  : " + emps);
    }
}
