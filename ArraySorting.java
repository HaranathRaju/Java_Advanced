import java.util.*;

public class ArraySorting {
    public static void main(String[] args) {
        List<String> list=new ArrayList<>(List.of("hi","hello","hat","hyderabad"));
        list.sort(Comparator.comparing(String::length));
        list.forEach(n -> System.out.println(n));
    }

    
}
