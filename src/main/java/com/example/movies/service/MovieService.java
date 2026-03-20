package com.example.movies.service;

import com.example.movies.dto.CreateMovieDTO;
import com.example.movies.dto.MovieDTO;
import com.example.movies.dto.UpdateMovieDTO;
import com.example.movies.entity.Movie;
import com.example.movies.mapper.MovieMapper;
import com.example.movies.repository.MovieRepository;
import org.springframework.stereotype.Service;
import com.example.movies.ResourceNotFoundException;

import java.util.List;

// Service layer handles business logic
@Service
public class MovieService {

    private final MovieRepository movieRepository;
    private final MovieMapper movieMapper;

    public MovieService(MovieRepository movieRepository, MovieMapper movieMapper) {
        this.movieRepository = movieRepository;
        this.movieMapper = movieMapper;
    }

    // Returns all movies as DTOs
    public List<MovieDTO> getAllMovies() {
        return movieRepository.findAll()
                .stream()
                .map(movieMapper::toDTO)
                .toList();
    }

    // Throws ResourceNotFoundException if not found
    public MovieDTO getMovieById(Long id) {
        Movie movie = movieRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Movie with id " + id + " not found"));
        return movieMapper.toDTO(movie);
    }

    public MovieDTO createMovie(CreateMovieDTO dto) {
        Movie movie = movieMapper.toEntity(dto);
        return movieMapper.toDTO(movieRepository.save(movie));
    }

    // Throws ResourceNotFoundException if not found
    public MovieDTO updateMovie(Long id, UpdateMovieDTO dto) {
        Movie movie = movieRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Movie with id " + id + " not found"));
        movieMapper.updateEntity(dto, movie);
        return movieMapper.toDTO(movieRepository.save(movie));
    }

    public void deleteMovie(Long id) {
        movieRepository.deleteById(id);
    }
}