import java.util.*;

class Employee {
    int id;
    String name;
    String department;
    double salary;

    public Employee(int id, String name, String department, double salary) {
        this.id = id;
        this.name = name;
        this.department = department;
        this.salary = salary;
    }

    public String toString() {
        return "id :" + id + " name: " + name + " department: " + department + " salary: " + salary;
    }

}

public class EmployeePerformanceSystem {
    public static void main(String[] args) {
        List<Employee> employees = List.of(
                new Employee(1, "tarun", "It", 100000),
                new Employee(2, "yash", "Hr", 40000),
                new Employee(3, "manoj", "It", 70000),
                new Employee(4, "haridhar", "Hr", 30000),
                new Employee(5, "mahidhar", "Hr", 60000));

        employees.stream()
                .filter(n -> n.department.equalsIgnoreCase("It") && n.salary > 50000)
                .forEach(n -> System.out.println(n));

        long count = employees.stream()
                .filter(n -> n.department.equalsIgnoreCase("Hr"))
                .count();
        System.out.println("employees belong to Hr are: " + count);

        Optional<Employee> highsalaryemployee = employees.stream()
                .max(Comparator.comparingDouble(n -> n.salary));

        highsalaryemployee.ifPresentOrElse(
                n -> System.out.println(n),
                () -> System.out.println("employee not found"));

    }

}
