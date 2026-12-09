package practice;

import java.util.*;
import java.util.stream.Collectors;

record Movie(String title, String genre, int rating, boolean watched) {
}

public class MovieWishlist {
    public static void main(String[] args) {
        List<Movie> movies = List.of(
                new Movie("Inception", "Sci-Fi", 9, true),
                new Movie("Arrival", "Sci-Fi", 8, true),
                new Movie("The Godfather", "Drama", 10, false),
                new Movie("Superbad", "Comedy", 7, true),
                new Movie("Parasite", "Drama", 9, true),
                new Movie("Dune", "Sci-Fi", 8, false)
        );

        // 1. TreeMap<String, Integer> of genre -> max rating
        System.out.println(String.valueOf(movies.stream().collect(
                Collectors.toMap(movie -> movie.genre(), movie -> movie.rating(),
                        Integer::max, TreeMap::new))));

        // 2. Unmodifiable List<String> of watched movie titles
        System.out.println(movies.stream().filter(Movie::watched)
                .collect(Collectors.mapping(Movie::title, Collectors.toUnmodifiableList())));

        // 3. Distinct genres of unwatched movies in a List, sorted Z -> A via Collections.sort(...)
        List<String> mov = movies.stream().filter(movie -> !movie.watched())
                .map(Movie::title).collect(Collectors.toList());
        Collections.sort(mov, (movie1, movie2) -> movie2.compareTo(movie1));
        System.out.println(mov);

    }
}
/*
output:
{Comedy=7, Drama=10, Sci-Fi=9}
[Inception, Arrival, Superbad, Parasite]
[The Godfather, Dune]
 */