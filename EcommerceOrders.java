import java.util.*;
import java.util.stream.Collectors;

class Order {
    int id;
    String customerName;
    double totalAmount;
    String status;

    Order(int id, String customerName, double totalAmount, String status) {
        this.id = id;
        this.customerName = customerName;
        this.totalAmount = totalAmount;
        this.status = status;
    }

    public String toString() {
        return "id: " + id + " name: " + customerName + " totalamount: " + totalAmount + " status: " + status;
    }

}

public class EcommerceOrders {
    public static void main(String[] args) {
        List<Order> orders = new ArrayList<>();
        Order o1 = new Order(1, "tarun", 11000, "delivered");
        Order o2 = new Order(2, "manoj", 12000, "pending");
        Order o3 = new Order(3, "yash", 8000, "cancelled");
        Order o4 = new Order(4, "mahindhar", 7000, "pending");
        Order o5 = new Order(5, "rahul", 5000, "delivered");
        orders.add(o1);
        orders.add(o2);
        orders.add(o3);
        orders.add(o4);
        orders.add(o5);

        orders.stream()
                .filter(n -> n.totalAmount > 10000)
                .forEach(n -> System.out.println(n.customerName));

        boolean getstatus = orders.stream()
                .anyMatch(n -> n.status.equalsIgnoreCase("cancelled"));
        System.out.println("any order is in cancelled status: " + getstatus);

        Optional<Order> smallamount = orders.stream()
                .min(Comparator.comparingDouble(n -> n.totalAmount));
        if (smallamount.isPresent()) {
            System.out.println(smallamount.get());
        } else {
            System.out.println("list is empty");
        }

        Set<String> unique = orders.stream()
                .map(n -> n.status)
                .collect(Collectors.toSet());
        System.out.println("unique status set: " + unique);

    }

}
