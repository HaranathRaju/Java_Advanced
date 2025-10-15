
import java.util.function.*;
class Calculator {
    int method(int a,int b) {
        return a*b;
    }
}
public class ObjectReferenceInstance  {
    public static void main(String[] args) {
        Calculator c=new Calculator();

        BiFunction<Integer,Integer,Integer> mul= c::method;
        int result =mul.apply(4,5);
        System.out.println(result);
        
    }
}