import java.util.UUID;
import java.util.function.Supplier;

public class SupplierExample {
    public static void main(String[] args) {
        Supplier<String> randomUUIDSupplier = () -> UUID.randomUUID().toString();
        System.out.println("Random UUID: " + randomUUIDSupplier.get());
        System.out.println("Another UUID: " + randomUUIDSupplier.get());
    }
}