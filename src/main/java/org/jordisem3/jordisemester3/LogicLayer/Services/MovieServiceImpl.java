package org.jordisem3.jordisemester3.LogicLayer.Services;


import org.jordisem3.jordisemester3.DataLayer.entity.MovieEntity;
import org.jordisem3.jordisemester3.DataLayer.repositories.Interface.MovieRepo;
import org.jordisem3.jordisemester3.LogicLayer.Interfaces.MovieService;
import org.jordisem3.jordisemester3.LogicLayer.Movie;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.text.SimpleDateFormat;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class MovieServiceImpl implements MovieService {

    @Autowired
    private MovieRepo movieRepo;

    @Override
    public Movie getMovieById(String id) {
        return movieRepo.findById(id)
                .map(entity -> new Movie(entity.getId(), entity.getTitle(), entity.getYear(),
                        new SimpleDateFormat("yyyy-MM-dd").format(entity.getReleaseDate()),
                        String.valueOf(entity.getRuntime()), entity.getDirector(),
                        entity.getGenre(), entity.getImageUrl()))
                .orElse(null);
    }
    @Override
    public List<Movie> getMovies() {
        return movieRepo.findAll().stream()
                .map(entity -> new Movie(entity.getId(), entity.getTitle(), entity.getYear(),
                        new SimpleDateFormat("yyyy-MM-dd").format(entity.getReleaseDate()),
                        String.valueOf(entity.getRuntime()), entity.getDirector(),
                        entity.getGenre(), entity.getImageUrl()))
                .collect(Collectors.toList());
    }

    @Override
    public Page<Movie> getMovies(Pageable pageable) {
        return movieRepo.findAll(pageable).map(entity ->
                new Movie(entity.getId(), entity.getTitle(), entity.getYear(),
                        new SimpleDateFormat("yyyy-MM-dd").format(entity.getReleaseDate()),
                        String.valueOf(entity.getRuntime()), entity.getDirector(),
                        entity.getGenre(), entity.getImageUrl()));
    }

    @Override
    public List<Movie> getMoviesByGenre(String genre) {
        return this.getMovies().stream()
                .filter(movie -> movie.getGenre().equalsIgnoreCase(genre))
                .collect(Collectors.toList());
    }

    @Override
    public Movie addMovie(Movie movie) {
        if (movie == null) {
            throw new IllegalArgumentException("Movie cannot be null");
        }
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
        movieRepo.save(entity);
        return movie;
    }
//    @Override
//    public void deleteMovie(String id) {
//        movieRepo.findById(id).ifPresentOrElse(
//                movieRepo::delete,
//                () -> { throw new IllegalArgumentException("Movie with ID " + id + " not found."); }
//        );
//    }

}