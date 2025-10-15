import java.util.function.BiFunction;

class Person {
    private String name;
    private int age;

    public Person(String name, int age) {
        this.name = name;
        this.age = age;
    }

    @Override
    public String toString() {
        return "Person{name='" + name + "', age=" + age + "}";
    }
}

public class ConstructorReference {
    public static void main(String[] args) {
        BiFunction<String, Integer, Person> personCreator = Person::new;
        Person p1 = personCreator.apply("Alice", 25);
        Person p2 = personCreator.apply("Bob", 30);
        System.out.println(p1);
        System.out.println(p2);
    }
}