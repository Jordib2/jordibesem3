package org.jordisem3.jordisemester3.Controller;

import org.jordisem3.jordisemester3.LogicLayer.Interfaces.MovieService;
import org.jordisem3.jordisemester3.LogicLayer.Movie;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/movies")
public class MovieController {

    @Autowired
    private MovieService movieService;

    @GetMapping("/{id}")
    public Movie getMovieById(@PathVariable String id) {
        return  movieService.getMovieById(id);
    }

    @GetMapping
    public List<Movie> getMovies() {
        return (List<Movie>) movieService.getMovies();
    }

    @GetMapping("/genre/{genre}")
    public List<Movie> getMoviesByGenre(@PathVariable String genre) {
        return (List<Movie>) movieService.getMoviesByGenre(genre);
    }
    @PostMapping
    public Movie addMovie(@RequestBody Movie movie) {
        return movieService.addMovie(movie);
    }
}
