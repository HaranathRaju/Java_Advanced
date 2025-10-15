import java.util.List;

class Printer {
    public void printMessage(String msg) {
        System.out.println(msg);
    }
}

public class InstanceMethodReference {
    public static void main(String[] args) {
        List<String> messages = List.of("Hello", "Functional Interfaces", "Java Method Reference");
        Printer printer = new Printer();
        messages.forEach(printer::printMessage);
    }
}
