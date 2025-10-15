import java.util.function.BinaryOperator;

public class BinaryOperatorExample {
    public static void main(String[] args) {
        int num1 = 18;
        int num2 = 16;
        BinaryOperator<Integer> bo = (a, b) -> (a > b) ? a : b;
        System.out.println(bo.apply(num1, num2));
    }
}

