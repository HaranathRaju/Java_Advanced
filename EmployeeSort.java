import java.util.*;

class Employee {
    String name;
    int id;
    Employee (String name,int id) {
        this.name=name;
        this.id=id;
    }
}

public class EmployeeSort {
    public static void main(String[] args) {
        List<Employee> list=new ArrayList<>();
        Employee e1=new Employee("tarun", 12);
        Employee e2=new Employee("hari", 22);
        Employee e3=new Employee("yash",9);
        Employee e4=new Employee("manoj", 17);

        list.add(e1);
        list.add(e2);
        list.add(e3);
        list.add(e4);
        list.sort((x,y) -> Integer.compare(x.id, y.id));
        list.forEach(x-> System.out.println(x.name));
    }
    
}
