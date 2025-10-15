import java.util.*;

class Student {
    int id;
    String name;
    int score;
    Student(int id,String name,int score) {
        this.id=id;
        this.name=name;
        this.score=score;
    }
    public String toString() {
        return "id: "+id+" name: "+name+ " score: "+score;
    }
}
public class StudentResultProcessing {
    public static void main(String[] args) {
        List<Student> students=List.of(
            new Student(1,"Surya",56),
            new Student(2,"Suhas",68),
            new Student(3,"Anand",28),
            new Student(4,"tarun",75),
            new Student(5,"hemanth",42)
        );

        Optional<Student> firststudent=students.stream()
        .filter(n -> n.name.startsWith("S"))
        .findFirst();
        if (firststudent.isPresent()) {
            System.out.println(firststudent.get());
        } else {
            System.out.println("no student found");
        }

        boolean allpass=students.stream()
        .allMatch(n -> n.score>=35);
        System.out.println("all students are passed: "+allpass);

        OptionalDouble average=students.stream()
        .mapToDouble(n -> n.score)
        .average();
        if (average.isPresent()) {
            System.out.println(average.getAsDouble());
        } else {
            System.out.println("list is empty");
        }
    }
}