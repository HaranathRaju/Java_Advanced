import java.util.*;

public class Distinct {
    public static void main(String[] args) {
        List<Integer> list=new ArrayList<>(List.of(1,3,3,4,5,5,6,7,8,8));

        list.stream()
        .distinct()
        .forEach(System.out::println);
    }
    
}
