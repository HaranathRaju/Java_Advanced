import java.util.*;

class Transaction {
    int id;
    String accountnumber;
    double amount;
    String type;

    Transaction(int id, String accountnumber, double amount, String type) {
        this.id = id;
        this.accountnumber = accountnumber;
        this.amount = amount;
        this.type = type;
    }

    public String toString() {
        return "id: " + id + " accno: " + accountnumber + " amount: " + amount + " type: " + type;
    }
}

public class BankingTransactions {
    public static void main(String[] args) {
        List<Transaction> transactions = List.of(
                new Transaction(1, "1234", 10000, "credit"),
                new Transaction(2, "2345", 6000, "debit"),
                new Transaction(3, "4567", 3000, "debit"),
                new Transaction(4, "6789", 7000, "debit"),
                new Transaction(5, "9876", 4000, "credit"));

        transactions.stream()
                .filter(n -> n.type.equalsIgnoreCase("debit") && n.amount > 5000)
                .forEach(System.out::println);

        double total = transactions.stream()
                .map(n -> n.amount)
                .reduce(0.0, (a, b) -> a + b);
        System.out.println("total transaction amount: " + total);

        Optional<Transaction> firstcredit = transactions.stream()
                .filter(n -> n.type.equalsIgnoreCase("credit"))
                .findFirst();

        Transaction credTransaction = firstcredit
                .orElseThrow(() -> new RuntimeException("transaction not found"));
        System.out.println("first credited transaction is: " + credTransaction);
    }

}
