package org.jordisem3.jordisemester3;

import org.jordisem3.jordisemester3.DataLayer.repositories.MovieRepoImpl;
import org.jordisem3.jordisemester3.LogicLayer.Interfaces.MovieService;
import org.jordisem3.jordisemester3.LogicLayer.Movie;
import org.jordisem3.jordisemester3.LogicLayer.Services.MovieServiceImpl;
import org.jordisem3.jordisemester3.DataLayer.repositories.MovieRepoImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

class MovieServiceTest {

    @Mock
    private MovieRepoImpl movieRepo;

    @InjectMocks
    private MovieServiceImpl movieServiceImpl;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void testGetMovieById() {
        Movie movie = movieServiceImpl.getMovieById("1");
        assertEquals("Inception", movie.getTitle());
        assertEquals("2010", movie.getYear());
        assertEquals("Sci-Fi", movie.getGenre());
    }

    @Test
    void testGetMovies() {
        List<Movie> movies = movieServiceImpl.getMovies();
        assertEquals(2, movies.size());
        assertEquals("Inception", movies.get(0).getTitle());
        assertEquals("The Matrix", movies.get(1).getTitle());
    }

    @Test
    void testGetMoviesByGenre() {
        List<Movie> sciFiMovies = movieServiceImpl.getMoviesByGenre("Sci-Fi");
        assertEquals(1, sciFiMovies.size());
        assertEquals("Inception", sciFiMovies.get(0).getTitle());
    }
}