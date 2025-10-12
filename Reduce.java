import java.util.*;

public class Reduce {
    public static void main(String[] args) {
        List<Integer> l=new ArrayList<>(List.of(1,2,3,4,5));
        
        int product= l.stream()
        .reduce(1,(a,b) -> a*b);
        System.out.println("product of all numbers is : "+product);
    }
}