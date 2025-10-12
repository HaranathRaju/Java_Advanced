import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class Sorted {
    public static void main(String[] args) {
        List<String> list=new ArrayList<>(List.of("dog","tree","puppy","cat","rat"));
        list.stream()
        .sorted(Comparator.reverseOrder())
        .forEach(System.out::println);
    }
}
