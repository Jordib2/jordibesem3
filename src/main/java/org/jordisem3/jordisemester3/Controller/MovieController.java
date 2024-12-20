package org.jordisem3.jordisemester3.Controller;

import org.jordisem3.jordisemester3.LogicLayer.Interfaces.MovieService;
import org.jordisem3.jordisemester3.LogicLayer.Movie;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestMapping;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/movies")
public class MovieController {

    @Autowired
    private MovieService movieService;

    @GetMapping("/{id}")
    public Movie getMovieById(@PathVariable String id) {
        System.out.println("Received movie ID: " + id);  // Log the movie ID received from the client
        return movieService.getMovieById(id);
    }

    @GetMapping
    public Page<Movie> getMovies(@RequestParam(defaultValue = "0") int page,
                                 @RequestParam(defaultValue = "5") int size) {
        Pageable pageable = PageRequest.of(page, size);
        return movieService.getMovies(pageable);
    }

    @GetMapping("/genre/{genre}")
    public List<Movie> getMoviesByGenre(@PathVariable String genre) {
        return (List<Movie>) movieService.getMoviesByGenre(genre);
    }
    @PostMapping
    public ResponseEntity<Movie> addMovie(@Valid @RequestBody Movie movie) {
        System.out.println("Received movie: " + movie);
        Movie addedMovie = movieService.addMovie(movie);
        return ResponseEntity.status(HttpStatus.CREATED).body(addedMovie);
    }

//    @DeleteMapping("/{id}")
//    public ResponseEntity<Void> deleteMovie(@PathVariable String id) {
//        try {
//            System.out.println("Deleting movie with ID: " + id); // Log the movie ID
//            movieService.deleteMovie(id);
//            return ResponseEntity.noContent().build();
//        } catch (Exception e) {
//            System.err.println("Error deleting movie: " + e.getMessage()); // Log any exception
//            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
//        }
//    }
    @PutMapping("/{id}")

    public ResponseEntity<Movie> updateMovie(@PathVariable String id, @Valid @RequestBody Movie updatedMovie) {
        try {
            Movie existingMovie = movieService.getMovieById(id);
            if (existingMovie == null) {
                return ResponseEntity.notFound().build();
            }

            // Update movie details
            updatedMovie.setId(id);
            Movie savedMovie = movieService.addMovie(updatedMovie); // Update logic in service
            return ResponseEntity.ok(savedMovie);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

}
