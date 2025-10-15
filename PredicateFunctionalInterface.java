import java.util.Scanner;
import java.util.function.Predicate;

public class PredicateFunctionalInterface {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("enter the string: ");
        String str = sc.nextLine();

        Predicate<String> pre = s -> s.length() > 5;

        System.out.println(pre.test(str));
    }
}
