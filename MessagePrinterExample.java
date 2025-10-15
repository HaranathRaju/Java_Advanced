@FunctionalInterface
interface MessagePrinter {
    void print(String msg);
}

public class MessagePrinterExample {
    public static void main(String[] args) {
        MessagePrinter lambdaPrinter = msg -> System.out.println("Lambda: " + msg);
        lambdaPrinter.print("Hello Lambda");

        MessagePrinter staticPrinter = MessagePrinterExample::staticPrint;
        staticPrinter.print("Hello Static Method");

        MessagePrinter instancePrinter = new MessagePrinterExample()::instancePrint;
        instancePrinter.print("Hello Instance Method");
    }

    public static void staticPrint(String msg) {
        System.out.println("Static: " + msg);
    }

    public void instancePrint(String msg) {
        System.out.println("Instance: " + msg);
    }
}
