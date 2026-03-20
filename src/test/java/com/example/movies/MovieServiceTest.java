package com.example.movies.service;

import com.example.movies.dto.MovieDTO;
import com.example.movies.entity.Movie;
import com.example.movies.mapper.MovieMapper;
import com.example.movies.repository.MovieRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import com.example.movies.dto.CreateMovieDTO;
import java.util.Optional;
import com.example.movies.dto.UpdateMovieDTO;


import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class MovieServiceTest {

    @Mock
    private MovieRepository movieRepository;

    @Mock
    private MovieMapper movieMapper;

    @InjectMocks
    private MovieService movieService;

    @Test
    void getAllMovies_shouldReturnListOfMovieDTOs() {
        Movie movie = new Movie();
        MovieDTO movieDTO = new MovieDTO();

        when(movieRepository.findAll()).thenReturn(List.of(movie));
        when(movieMapper.toDTO(movie)).thenReturn(movieDTO);

        List<MovieDTO> result = movieService.getAllMovies();

        assertEquals(1, result.size());
        verify(movieRepository).findAll();
    }
    @Test
    void createMovie_shouldSaveAndReturnMovieDTO() {
        CreateMovieDTO createDTO = new CreateMovieDTO();
        Movie movie = new Movie();
        MovieDTO movieDTO = new MovieDTO();

        when(movieMapper.toEntity(createDTO)).thenReturn(movie);
        when(movieRepository.save(movie)).thenReturn(movie);
        when(movieMapper.toDTO(movie)).thenReturn(movieDTO);

        MovieDTO result = movieService.createMovie(createDTO);

        assertNotNull(result);
        verify(movieRepository).save(movie);
    }
    @Test
    void deleteMovie_shouldCallDeleteById() {
        movieService.deleteMovie(1L);
        verify(movieRepository).deleteById(1L);
    }
    @Test
    void getMovieById_shouldReturnMovieDTO() {
        Movie movie = new Movie();
        MovieDTO movieDTO = new MovieDTO();

        when(movieRepository.findById(1L)).thenReturn(Optional.of(movie));
        when(movieMapper.toDTO(movie)).thenReturn(movieDTO);

        MovieDTO result = movieService.getMovieById(1L);

        assertNotNull(result);
        verify(movieRepository).findById(1L);
    }
    @Test
    void updateMovie_shouldUpdateAndReturnMovieDTO() {
        UpdateMovieDTO updateDTO = new UpdateMovieDTO();
        Movie movie = new Movie();
        MovieDTO movieDTO = new MovieDTO();

        when(movieRepository.findById(1L)).thenReturn(Optional.of(movie));
        when(movieRepository.save(movie)).thenReturn(movie);
        when(movieMapper.toDTO(movie)).thenReturn(movieDTO);

        MovieDTO result = movieService.updateMovie(1L, updateDTO);

        assertNotNull(result);
        verify(movieRepository).save(movie);
    }
}