
import java.util.Scanner;

interface Calculator {
    int calculation(int a, int b);
}

public class CustomFunctionalInterface {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("enter the number1: ");
        int num1 = sc.nextInt();
        System.out.print("enter the number2: ");
        int num2 = sc.nextInt();

        Calculator add = (a, b) -> a + b;
        Calculator sub = (a, b) -> a - b;
        Calculator mul = (a, b) -> a * b;
        Calculator div = (a, b) -> a / b;

        System.out.println("addition: " + add.calculation(num1, num2));
        System.out.println("subtraction: " + sub.calculation(num1, num2));
        System.out.println("multiplication: " + mul.calculation(num1, num2));
        System.out.println("division: " + div.calculation(num1, num2));

    }

}
