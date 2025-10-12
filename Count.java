import java.util.*;

public class Count {
    public static void main(String[] args) {
        List<String> l=new ArrayList<>(List.of("Anil","tarun","hari","Adithya","Ashok"));
        long count=l.stream()
        .filter(n -> n.startsWith("A"))
        .count();
        System.out.println("names starts with A are: "+count);
    }
}
