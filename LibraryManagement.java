import java.util.*;
import java.util.stream.Collectors;

class Book {
    int id;
    String title;
    String author;
    double price;

    Book(int id, String title, String author, double price) {
        this.id = id;
        this.title = title;
        this.author = author;
        this.price = price;
    }

    public String toString() {
        return "id :" + id + " title: " + title + " author: " + author + " price: " + price;
    }
}

public class LibraryManagement {
    public static void main(String[] args) {
        List<Book> books = new ArrayList<>();
        Book b1 = new Book(1, "java", "jhon", 750);
        Book b2 = new Book(2, "python", "bob", 550);
        Book b3 = new Book(3, "c#", "carley", 350);
        Book b4 = new Book(4, "html", "tyson", 300);
        Book b5 = new Book(5, "css", "tyson", 450);
        Book b6 = new Book(6, "javascript", "mike", 650);
        books.add(b1);
        books.add(b2);
        books.add(b3);
        books.add(b4);
        books.add(b5);
        books.add(b6);

        books.stream()
                .filter(n -> n.price > 500)
                .sorted(Comparator.comparingDouble(n -> n.price))
                .forEach(n -> System.out.println(n));

        Set<String> uniquebooks = books.stream()
                .map(n -> n.author)
                .collect(Collectors.toSet());
        System.out.println(uniquebooks);

        Optional<Book> expensivebook = books.stream()
                .max(Comparator.comparingDouble(n -> n.price));

        if (expensivebook.isPresent()) {
            System.out.println(expensivebook.get());
        } else {
            System.out.println("No books available");
        }

    }

}
