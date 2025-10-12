import java.util.*;

public class Peek {
    public static void main(String[] args) {
        List<Integer> list=new ArrayList<>(List.of(1,2,3,4,5,6,7,8,9,10));
        list.stream()
        .filter(n -> n % 2 == 0)
        .peek(n -> System.out.print("even: "))
        .forEach(System.out::println);
    }

}

