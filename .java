/*
 * Netflix-like Backend (Java Spring Boot)
 * This is a demo backend providing REST APIs to serve movies, categories, and search.
 *
 * Requirements:
 * - Java 17+
 * - Spring Boot (3.x preferred)
 * - Build tool: Maven or Gradle
 *
 * To run:
 * mvn spring-boot:run
 *
 * Access APIs:
 * GET http://localhost:8080/api/movies
 * GET http://localhost:8080/api/movies/{id}
 * GET http://localhost:8080/api/categories
 * GET http://localhost:8080/api/search?query=keyword
 */

package com.netflix.demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.*;
import java.util.*;

@SpringBootApplication
public class NetflixBackendApplication {
    public static void main(String[] args) {
        SpringApplication.run(NetflixBackendApplication.class, args);
    }
}

@RestController
@RequestMapping("/api")
class MovieController {

    private final List<Movie> movies = new ArrayList<>();
    private final Map<String, List<Movie>> categories = new HashMap<>();

    public MovieController() {
        // sample movies
        Movie m1 = new Movie(1L, "Inception", "Sci-Fi", "A mind-bending thriller.",
                "https://image.tmdb.org/t/p/w500/qmDpIHrmpJINaRKAfWQfftjCdyi.jpg");
        Movie m2 = new Movie(2L, "The Dark Knight", "Action", "Batman faces Joker.",
                "https://image.tmdb.org/t/p/w500/1hRoyzDtpgMU7Dz4JF22RANzQO7.jpg");
        Movie m3 = new Movie(3L, "Interstellar", "Sci-Fi", "Exploring space and time.",
                "https://image.tmdb.org/t/p/w500/rAiYTfKGqDCRIIqo664sY9XZIvQ.jpg");

        movies.addAll(Arrays.asList(m1, m2, m3));

        categories.put("Trending", Arrays.asList(m1, m2));
        categories.put("Sci-Fi", Arrays.asList(m1, m3));
        categories.put("Action", Collections.singletonList(m2));
    }

    @GetMapping("/movies")
    public List<Movie> getAllMovies() {
        return movies;
    }

    @GetMapping("/movies/{id}")
    public Movie getMovieById(@PathVariable Long id) {
        return movies.stream()
                .filter(m -> m.getId().equals(id))
                .findFirst()
                .orElseThrow(() -> new RuntimeException("Movie not found"));
    }

    @GetMapping("/categories")
    public Map<String, List<Movie>> getCategories() {
        return categories;
    }

    @GetMapping("/search")
    public List<Movie> searchMovies(@RequestParam String query) {
        return movies.stream()
                .filter(m -> m.getTitle().toLowerCase().contains(query.toLowerCase()))
                .toList();
    }
}

class Movie {
    private Long id;
    private String title;
    private String genre;
    private String description;
    private String posterUrl;

    public Movie(Long id, String title, String genre, String description, String posterUrl) {
        this.id = id;
        this.title = title;
        this.genre = genre;
        this.description = description;
        this.posterUrl = posterUrl;
    }

    public Long getId() { return id; }
    public String getTitle() { return title; }
    public String getGenre() { return genre; }
    public String getDescription() { return description; }
    public String getPosterUrl() { return posterUrl; }
}

