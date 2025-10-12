import java.util.*;

public class FindFirst {
    public static void main(String[] args) {
        List<String> list=new ArrayList<>(List.of("hi","apple","stream","puppy","turtle"));

        Optional<String> s1=list.stream()
        .filter(n -> n.length()>5)
        .findFirst();
        System.out.println("first word is: "+s1.orElse("none"));

        Optional<String> s2=list.stream()
        .filter(n -> n.length()>5)
        .findAny();
        System.out.println("the word is: "+s2.orElse("none"));
    }
    
}
