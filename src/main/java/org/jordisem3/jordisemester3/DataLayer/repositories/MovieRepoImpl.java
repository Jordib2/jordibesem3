package org.jordisem3.jordisemester3.DataLayer.repositories;

import org.jordisem3.jordisemester3.DataLayer.repositories.Interface.MovieRepo;
import org.jordisem3.jordisemester3.LogicLayer.Movie;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class MovieRepoImpl implements MovieRepo {
    private List<Movie> movies = new ArrayList<>();

    @Override
    public List<Movie> findAll() {
        return movies;
    }

    @Override
    public Movie save(Movie movie) {
        movies.add(movie);
        return movie;
    }
}