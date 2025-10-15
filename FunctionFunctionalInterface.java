import java.util.Scanner;
import java.util.function.Function;

public class FunctionFunctionalInterface {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("enter the integer: ");
        int num = sc.nextInt();

        Function<Integer, String> f = n -> n % 2 == 0 ? "even" : "odd";

        System.out.println(f.apply(num));
    }
}