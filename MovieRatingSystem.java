import java.util.Comparator;
import java.util.List;
import java.util.Optional;

class Movie {
    int id;
    String title;
    double rating;
    String genre;

    Movie(int id, String title, double rating, String genre) {
        this.id = id;
        this.title = title;
        this.rating = rating;
        this.genre = genre;
    }

    @Override
    public String toString() {
        return "id: " + id + " title: " + title + " rating: " + rating + " genre: " + genre;
    }
}

public class MovieRatingSystem {
    public static void main(String[] args) {
        List<Movie> movies = List.of(
                new Movie(1, "salaar", 8.5, "action"),
                new Movie(2, "kalki", 9.2, "scifi"),
                new Movie(3, "saaho", 6.5, "action"),
                new Movie(4, "bahubali", 9.5, "action"),
                new Movie(5, "pushpa", 7.5, "action"));

        movies.stream()
                .filter(n -> n.genre.equalsIgnoreCase("action") && n.rating > 8)
                .forEach(n -> System.out.println(n));

        boolean status = movies.stream()
                .anyMatch(n -> n.genre.equalsIgnoreCase("comedy"));
        System.out.println("is any movie present with comedy genre: " + status);

        movies.stream()
                .sorted(Comparator.comparingDouble(n -> -n.rating))
                .limit(3)
                .forEach(n -> System.out.println(n));

        Optional<Movie> highestrated = movies.stream()
                .max(Comparator.comparingDouble(n -> n.rating));
        if (highestrated.isPresent()) {
            System.out.println(highestrated.get());
        } else {
            System.out.println("list is empty");
        }
    }

}
