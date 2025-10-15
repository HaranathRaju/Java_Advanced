@FunctionalInterface

interface StringOperation {
    String apply(String s);
}


public class StringOperationExample {
    public static void main(String[] args) {

        StringOperation rev=s -> new StringBuilder(s).reverse().toString();
        System.out.println(rev.apply("haranath"));

        StringOperation upperOp = String::toUpperCase;
        System.out.println("Uppercase: " + upperOp.apply("Lambda"));
    
    }
    
}
