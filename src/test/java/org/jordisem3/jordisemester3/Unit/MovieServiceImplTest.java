package org.jordisem3.jordisemester3.Unit;

import org.jordisem3.jordisemester3.DataLayer.entity.MovieEntity;
import org.jordisem3.jordisemester3.DataLayer.repositories.Interface.MovieRepo;
import org.jordisem3.jordisemester3.LogicLayer.Movie;
import org.jordisem3.jordisemester3.LogicLayer.Services.MovieServiceImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Date;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class MovieServiceImplTest {

    @Mock
    private MovieRepo movieRepo;

    @InjectMocks
    private MovieServiceImpl movieService;

    private MovieEntity sampleMovieEntity;
    private Movie sampleMovie;

    @BeforeEach
    void setUp() {
        // Arrange: Initialize mocks and create sample data
        MockitoAnnotations.openMocks(this);

        sampleMovieEntity = MovieEntity.builder()
                .id("1")
                .title("Inception")
                .year("2010")
                .releaseDate(new Date())
                .runtime(148)
                .director("Christopher Nolan")
                .genre("Sci-Fi")
                .imageUrl("http://example.com/image.jpg")
                .build();

        sampleMovie = new Movie(
                "1",
                "Inception",
                "2010",
                new SimpleDateFormat("yyyy-MM-dd").format(new Date()),
                "148",
                "Christopher Nolan",
                "Sci-Fi",
                "http://example.com/image.jpg"
        );
    }

    // HAPPY FLOWS

    @Test
    void getMovieById_Success() {
        // Arrange
        when(movieRepo.findById("1")).thenReturn(Optional.of(sampleMovieEntity));

        // Act
        Movie result = movieService.getMovieById("1");

        // Assert
        assertNotNull(result, "Result should not be null");
        assertEquals(sampleMovie.getId(), result.getId(), "Movie ID should match");
        verify(movieRepo, times(1)).findById("1");
    }

    @Test
    void getMovies_Success() {
        // Arrange
        when(movieRepo.findAll()).thenReturn(Arrays.asList(sampleMovieEntity));

        // Act
        var result = movieService.getMovies();

        // Assert
        assertNotNull(result, "Result should not be null");
        assertEquals(1, result.size(), "Result size should match");
        verify(movieRepo, times(1)).findAll();
    }

    @Test
    void getMoviesByGenre_Success() {
        // Arrange
        when(movieRepo.findAll()).thenReturn(Arrays.asList(sampleMovieEntity));

        // Act
        var result = movieService.getMoviesByGenre("Sci-Fi");

        // Assert
        assertNotNull(result, "Result should not be null");
        assertEquals(1, result.size(), "Filtered result size should match");
        verify(movieRepo, times(1)).findAll();
    }

    @Test
    void addMovie_Success() {
        // Arrange
        when(movieRepo.save(any(MovieEntity.class))).thenReturn(sampleMovieEntity);

        // Act
        Movie result = movieService.addMovie(sampleMovie);

        // Assert
        assertNotNull(result, "Result should not be null");
        assertEquals(sampleMovie.getId(), result.getId(), "Saved movie ID should match");
        verify(movieRepo, times(1)).save(any(MovieEntity.class));
    }

    // NOT FOUND OR EXCEPTION FLOWS

    @Test
    void getMovieById_NotFound() {
        // Arrange
        when(movieRepo.findById("999")).thenReturn(Optional.empty());

        // Act
        Movie result = movieService.getMovieById("999");

        // Assert
        assertNull(result, "Result should be null when the movie ID is not found");
        verify(movieRepo, times(1)).findById("999");
    }

    @Test
    void getMoviesByGenre_NotFound() {
        // Arrange
        when(movieRepo.findAll()).thenReturn(Arrays.asList());

        // Act
        var result = movieService.getMoviesByGenre("UnknownGenre");

        // Assert
        assertNotNull(result, "Result should not be null but an empty list");
        assertTrue(result.isEmpty(), "Result list should be empty for unknown genre");
        verify(movieRepo, times(1)).findAll();
    }

    @Test
    void addMovie_NullMovie_ThrowsException() {
        // Act & Assert
        assertThrows(IllegalArgumentException.class, () -> movieService.addMovie(null),
                "Adding a null movie should throw an IllegalArgumentException");
    }

    @Test
    void getMovieById_ExceptionThrown() {
        // Arrange
        when(movieRepo.findById("1")).thenThrow(new RuntimeException("Database error"));

        // Act & Assert
        Exception exception = assertThrows(RuntimeException.class, () -> movieService.getMovieById("1"),
                "Exception should propagate when an unexpected error occurs");

        assertEquals("Database error", exception.getMessage(), "Exception message should match");
        verify(movieRepo, times(1)).findById("1");
    }
}