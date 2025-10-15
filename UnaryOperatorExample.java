
import java.util.function.UnaryOperator;

public class UnaryOperatorExample {
    public static void main(String[] args) {
        String str = "haranath";
        UnaryOperator<String> uo = s -> s.toUpperCase();
        System.out.println(uo.apply(str));
    }
}
