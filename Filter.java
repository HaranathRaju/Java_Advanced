import java.util.*;

public class Filter {
    public static void main(String[] args) {
        List<Integer> list=new ArrayList<>(List.of(10,34,56,78,32,92,43));
        list.stream()
        .filter(n -> n>50)
        .forEach(System.out::println);
    }
}