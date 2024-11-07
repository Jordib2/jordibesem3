package org.jordisem3.jordisemester3;

import org.jordisem3.jordisemester3.LogicLayer.Movie;
import org.jordisem3.jordisemester3.LogicLayer.Services.MovieServiceImpl;
import org.jordisem3.jordisemester3.DataLayer.MovieRepository;
import org.jordisem3.jordisemester3.DataLayer.entity.MovieEntity;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.*;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class) // This will automatically initialize mocks
public class MovieServiceImplTest {

    @Mock
    private MovieRepository movieRepository; // Mock the repository

    @InjectMocks
    private MovieServiceImpl movieService;  // Inject the mock into the service

    private Movie mockMovie;
    private MovieEntity mockMovieEntity;

    @BeforeEach
    public void setUp() throws ParseException {
        // Prepare the mock data
        mockMovie = new Movie("1", "Inception", "2010", "2010-07-16", "148", "Christopher Nolan", "Sci-Fi", "image_url");

        mockMovieEntity = MovieEntity.builder()
                .id("1")
                .title("Inception")
                .year("2010")
                .releaseDate(new SimpleDateFormat("yyyy-MM-dd").parse("2010-07-16"))
                .runtime(148)
                .director("Christopher Nolan")
                .genre("Sci-Fi")
                .imageUrl("image_url")
                .build();
    }

    @Test
    public void testGetMovieById_Success() {
        // Arrange: Mock the repository to return a movie
        when(movieRepository.findById("1")).thenReturn(Optional.of(mockMovieEntity));

        // Act: Call the service method
        Movie result = movieService.getMovieById("1");

        // Assert: Verify the result
        assertNotNull(result);
        assertEquals("Inception", result.getTitle());
        assertEquals("Sci-Fi", result.getGenre());
        verify(movieRepository, times(1)).findById("1");
    }

    @Test
    public void testGetMovieById_NotFound() {
        // Arrange: Mock the repository to return an empty Optional
        when(movieRepository.findById("1")).thenReturn(Optional.empty());

        // Act: Call the service method
        Movie result = movieService.getMovieById("1");

        // Assert: Verify the result is null when movie not found
        assertNull(result);
        verify(movieRepository, times(1)).findById("1");
    }

    @Test
    public void testGetMovies_Success() {
        // Arrange: Mock the repository to return a list of movies
        when(movieRepository.findAll()).thenReturn(Arrays.asList(mockMovieEntity));

        // Act: Call the service method
        List<Movie> movies = movieService.getMovies();

        // Assert: Verify the result
        assertNotNull(movies);
        assertEquals(1, movies.size());
        assertEquals("Inception", movies.get(0).getTitle());
        verify(movieRepository, times(1)).findAll();
    }

    @Test
    public void testGetMoviesByGenre() {
        // Arrange: Mock the repository to return a list of movies
        when(movieRepository.findAll()).thenReturn(Arrays.asList(mockMovieEntity));

        // Act: Call the service method
        List<Movie> movies = movieService.getMoviesByGenre("Sci-Fi");

        // Assert: Verify the result
        assertNotNull(movies);
        assertEquals(1, movies.size());
        assertEquals("Inception", movies.get(0).getTitle());
        verify(movieRepository, times(1)).findAll();
    }

    @Test
    public void testAddMovie_Success() {
        // Arrange: Mock the repository to return the movie entity
        when(movieRepository.save(any(MovieEntity.class))).thenReturn(mockMovieEntity);

        // Act: Call the service method to add a movie
        Movie result = movieService.addMovie(mockMovie);

        // Assert: Verify the result
        assertNotNull(result);
        assertEquals("Inception", result.getTitle());
        verify(movieRepository, times(1)).save(any(MovieEntity.class));
    }
}
