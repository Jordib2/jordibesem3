package org.jordisem3.jordisemester3.LogicLayer.Interfaces;

import org.jordisem3.jordisemester3.LogicLayer.Movie;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface MovieService {

    Movie getMovieById(String id);
    List<Movie> getMovies(); // Existing method

    Page<Movie> getMovies(Pageable pageable); // New paginated method

    List<Movie> getMoviesByGenre(String genre);

    Movie addMovie(Movie movie);

//    void deleteMovie(String id);
}