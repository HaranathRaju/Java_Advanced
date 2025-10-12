import java.util.*;

class Employee {
    String name;
    double salary;
    Employee(String name,double salary) {
        this.name=name;
        this.salary=salary;
    }

    public String toString() {
        return "name: "+name+" salary: "+salary;
    } 
}
public class MinMax {
    public static void main(String[] args) {
        List<Employee> list=new ArrayList<>();
        Employee e1=new Employee("tarun", 20000);
        Employee e2=new Employee("dheeraj", 40000);
        Employee e3=new Employee("manoj", 30000);
        Employee e4=new Employee("jaya", 50000);

        list.add(e1);
        list.add(e2);
        list.add(e3);
        list.add(e4);

        Optional<Employee> maxsalary= list.stream()
        .max(Comparator.comparingDouble(n -> n.salary));
        System.out.println(maxsalary);

        Employee minsalary=list.stream()
        .min(Comparator.comparingDouble(n -> n.salary))
        .get();
        System.out.println(minsalary);
    }

}
