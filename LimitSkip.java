import java.util.*;

public class LimitSkip {
    public static void main(String[] args) {
        ArrayList<Integer> list=new ArrayList<>(List.of(1,2,3,4,5,6,7,8,9,10));
        list.stream()
        .skip(2)
        .filter(n -> n%2==0)
        .limit(3)
        .forEach(System.out::println);
    }
    
}
