import java.util.*;

class Student {
    String name;
    int marks;
    Student(String name,int marks) {
        this.name=name;
        this.marks=marks;
    }
    public String toString() {
        return "name: "+name+" marks: "+marks;
    }

}
public class AnyMatch {
    public static void main(String[] args) {
        List<Student> list=new ArrayList<>();
        Student s1=new Student("Tarun", 95);
        Student s2=new Student("Manoj", 82);
        Student s3=new Student("Ravi", 67);
        Student s4=new Student("Anu", 30);

        list.add(s1);
        list.add(s2);
        list.add(s3);
        list.add(s4);

        boolean b1=list.stream()
        .anyMatch(n -> n.marks>90);

        System.out.println("any student got more than 90 marks: "+b1);

        boolean b2=list.stream()
        .allMatch(n -> n.marks>=35);

        System.out.println("all students are pass : "+b2);

        boolean b3=list.stream()
        .noneMatch(n -> n.marks<35);

        System.out.println("no student failed: "+b3);
    }
    
}


