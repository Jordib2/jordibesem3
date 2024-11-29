package org.jordisem3.jordisemester3.LogicLayer.Interfaces;

import org.jordisem3.jordisemester3.LogicLayer.Movie;
import java.util.List;

public interface MovieService {

    Movie getMovieById(String id);

    List<Movie> getMovies();

    List<Movie> getMoviesByGenre(String genre);

    Movie addMovie(Movie movie);

    void deleteMovie(String id);
}