package org.jordisem3.jordisemester3.LogicLayer.Services;

import org.jordisem3.jordisemester3.DataLayer.repositories.MovieRepoImpl;
import org.jordisem3.jordisemester3.LogicLayer.Interfaces.MovieService;
import org.jordisem3.jordisemester3.LogicLayer.Movie;
import org.jordisem3.jordisemester3.DataLayer.repositories.MovieRepoImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.ArrayList;
import java.util.List;

@Service
public class MovieServiceImpl implements MovieService {
    @Autowired
    private MovieRepoImpl movieRepo;

    // Hardcoded movies
    private List<Movie> hardCodedMovies = List.of(
            new Movie("1", "Inception", "2010", "2010-07-16", "148", "Christopher Nolan", "Sci-Fi", ""),
            new Movie("2", "The Matrix", "1999", "1999-03-31", "136", "Wachowskis", "Action", "")
    );
    @Autowired
    private MovieRepoImpl movieRepoImpl;

    public Movie getMovieById(String id) {
        // Fetching movies from the repo or returning a hardcoded movie if not found.
        return movieRepo.findAll().stream()
                .filter(movie -> movie.getId().equals(id))
                .findFirst()
                .orElse(hardCodedMovies.stream()
                        .filter(movie -> movie.getId().equals(id))
                        .findFirst()
                        .orElse(null));
    }

    public List<Movie> getMovies() {
        List<Movie> allMovies = new ArrayList<>(movieRepo.findAll());
        allMovies.addAll(hardCodedMovies); // Combine hardcoded and repo movies
        return allMovies; // Return combined list
    }

    public List<Movie> getMoviesByGenre(String genre) {
        List<Movie> movies = this.getMovies();
        return movies.stream()
                .filter(m -> m.getGenre().equalsIgnoreCase(genre))
                .toList();
    }

    public Movie addMovie(Movie movie) {
        if (movie.getTitle() == null || movie.getTitle().isEmpty()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Title is required");
        }

        movieRepo.save(movie); // Save movie to repository
        return movie;
    }
}