import java.util.function.Predicate;

public class PositiveLambda {
    public static void main(String[] args) {
        int[] arr = { 1, -1, 3, -2, 4, -5, 6, 7, -8, 9 };

        Predicate<Integer> pos = n -> n > 0;

        System.out.print("positive numbers are: ");

        for (int i : arr) {
            if (pos.test(i)) {
                System.out.print(i + " ");
            }
        }
    }
}
