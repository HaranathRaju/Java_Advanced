
import java.util.*;

public class Map {
    public static void main(String[] args) {
        List<String> list=new ArrayList<>(List.of("puppy","dog","tree","apples","hyderabad"));
        list.stream()
        .map(n -> n.length())
        .forEach(n -> System.out.println(n));
    } 
}
