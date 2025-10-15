import java.util.Scanner;
import java.util.*;

interface MathOperation {
    int operate(int n);
}

public class LambdaOperations {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the number : ");
        int num = sc.nextInt();
        MathOperation square = n -> n * n;
        MathOperation cube = n -> n * n * n;
        MathOperation factorial = n -> {
            int fact = 1;
            for (int i = 1; i <= n; i++) {
                fact = fact * i;
            }
            return fact;
        };
        System.out.println("square: " + square.operate(num));
        System.out.println("cube: " + cube.operate(num));
        System.out.println("factorial: " + factorial.operate(num));
    }
}
