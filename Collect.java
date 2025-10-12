import java.util.*;
import java.util.stream.Collectors;

public class Collect {
    public static void main(String[] args) {
        List<Integer> l=new ArrayList<>(List.of(1,2,3,4,4,5,6));

        Set<Integer> s=l.stream()
        .collect(Collectors.toSet());
        System.out.println(s);   
    }
}
