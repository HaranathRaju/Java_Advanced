import java.util.*;
public class ForEach {
    public static void main(String[] args) {
        List<String> l=new ArrayList<>(List.of("hi","to","pop","cap"));
        l.stream()
        .forEach(System.out::println);
    }
    
}
