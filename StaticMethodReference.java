import java.util.function.Predicate;

class NumberUtils {
    public static boolean isEven(int num) {
        return num % 2 == 0;
    }
}

public class StaticMethodReference {
    public static void main(String[] args) {
        Predicate<Integer> evenCheck = NumberUtils::isEven;
        int number1 = 10;
        int number2 = 7;

        System.out.println(number1 + " is even? " + evenCheck.test(number1));
        System.out.println(number2 + " is even? " + evenCheck.test(number2));
    }
}