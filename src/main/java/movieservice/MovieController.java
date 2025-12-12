package movieservice;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Random;

@RestController
public class MovieController {

    private final List<Movie> movies = List.of(
            new Movie("Inception", "Christopher Nolan"),
            new Movie("The Matrix", "The Wachowskis"),
            new Movie("Interstellar", "Christopher Nolan")
    );

    @GetMapping("/movies/random")
    public Movie getRandomMovie() {
        return movies.get(new Random().nextInt(movies.size()));
    }
}
