package org.jordisem3.jordisemester3;

import org.jordisem3.jordisemester3.LogicLayer.Movie;
import org.jordisem3.jordisemester3.Controller.MovieController;
import org.jordisem3.jordisemester3.LogicLayer.Services.MovieServiceImpl;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.web.servlet.MockMvc;

import java.util.Arrays;
import java.util.List;

import static org.mockito.ArgumentMatchers.anyString;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(MovieController.class)
class MovieControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private MovieServiceImpl movieServiceImpl;

    @Test
    void testGetMovieById() throws Exception {
        Movie movie = new Movie("1", "Inception", "2010", "2010-07-16", "148", "Christopher Nolan", "Sci-Fi","");

        Mockito.when(movieServiceImpl.getMovieById(anyString())).thenReturn(movie);

        mockMvc.perform(get("/movies/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.title").value("Inception"))
                .andExpect(jsonPath("$.year").value("2010"))
                .andExpect(jsonPath("$.genre").value("Sci-Fi"));
    }

    @Test
    void testGetMovies() throws Exception {
        List<Movie> movies = Arrays.asList(
                new Movie("1", "Inception", "2010", "2010-07-16", "148", "Christopher Nolan", "Sci-Fi",""),
                new Movie("2", "The Matrix", "1999", "1999-03-31", "136", "Wachowskis", "Action","")
        );

        Mockito.when(movieServiceImpl.getMovies()).thenReturn(movies);

        mockMvc.perform(get("/movies"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].title").value("Inception"))
                .andExpect(jsonPath("$[1].title").value("The Matrix"));
    }

    @Test
    void testGetMoviesByGenre() throws Exception {
        List<Movie> sciFiMovies = List.of(
                new Movie("1", "Inception", "2010", "2010-07-16", "148", "Christopher Nolan", "Sci-Fi","")
        );

        Mockito.when(movieServiceImpl.getMoviesByGenre("Sci-Fi")).thenReturn(sciFiMovies);

        mockMvc.perform(get("/movies/genre/Sci-Fi"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].title").value("Inception"));
    }
}