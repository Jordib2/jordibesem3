package org.jordisem3.jordisemester3.DataLayer.repositories.Interface;

import org.jordisem3.jordisemester3.LogicLayer.Movie;

import java.util.List;

public interface MovieRepo {
    List<Movie> findAll();
    Movie save(Movie movie);
}