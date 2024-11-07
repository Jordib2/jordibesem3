package org.jordisem3.jordisemester3.LogicLayer.Services;

import org.jordisem3.jordisemester3.DataLayer.MovieRepository;
import org.jordisem3.jordisemester3.DataLayer.entity.MovieEntity;
import org.jordisem3.jordisemester3.DataLayer.repositories.MovieRepoImpl;
import org.jordisem3.jordisemester3.LogicLayer.Interfaces.MovieService;
import org.jordisem3.jordisemester3.LogicLayer.Movie;
import org.jordisem3.jordisemester3.DataLayer.repositories.MovieRepoImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.List;

@Service
public class MovieServiceImpl implements MovieService {

    @Autowired
    private MovieRepository movieRepository;

    @Override
    public Movie getMovieById(String id) {
        return movieRepository.findById(id)
                .map(entity -> new Movie(entity.getId(), entity.getTitle(), entity.getYear(),
                        new SimpleDateFormat("yyyy-MM-dd").format(entity.getReleaseDate()),
                        String.valueOf(entity.getRuntime()), entity.getDirector(),
                        entity.getGenre(), entity.getImageUrl()))
                .orElse(null);
    }

    @Override
    public List<Movie> getMovies() {
        return movieRepository.findAll().stream()
                .map(entity -> new Movie(entity.getId(), entity.getTitle(), entity.getYear(),
                        new SimpleDateFormat("yyyy-MM-dd").format(entity.getReleaseDate()),
                        String.valueOf(entity.getRuntime()), entity.getDirector(),
                        entity.getGenre(), entity.getImageUrl()))
                .toList();
    }

    @Override
    public List<Movie> getMoviesByGenre(String genre) {
        return this.getMovies().stream()
                .filter(movie -> movie.getGenre().equalsIgnoreCase(genre))
                .toList();
    }

    @Override
    public Movie addMovie(Movie movie) {
        MovieEntity entity = MovieEntity.builder()
                .id(movie.getId())
                .title(movie.getTitle())
                .year(movie.getYear())
                .releaseDate(movie.getReleaseDate())
                .runtime(movie.getRuntime())
                .director(movie.getDirector())
                .genre(movie.getGenre())
                .imageUrl(movie.getImageUrl())
                .build();
        movieRepository.save(entity);
        return movie;
    }
}
