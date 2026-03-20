package com.example.movies.mapper;

import com.example.movies.dto.CreateMovieDTO;
import com.example.movies.dto.MovieDTO;
import com.example.movies.dto.UpdateMovieDTO;
import com.example.movies.entity.Movie;
import org.springframework.stereotype.Component;

// Handles conversion between Movie entity and DTOs
@Component
public class MovieMapper {

    // CreateMovieDTO to Movie entity
    public Movie toEntity(CreateMovieDTO dto) {
        Movie movie = new Movie();
        movie.setTitle(dto.getTitle());
        movie.setDescription(dto.getDescription());
        movie.setReleaseDate(dto.getReleaseDate());
        movie.setDirector(dto.getDirector());
        movie.setDurationMinutes(dto.getDurationMinutes());
        return movie;
    }

    // Updates existing Movie entity from UpdateMovieDTO
    public void updateEntity(UpdateMovieDTO dto, Movie movie) {
        movie.setTitle(dto.getTitle());
        movie.setDescription(dto.getDescription());
        movie.setReleaseDate(dto.getReleaseDate());
        movie.setDirector(dto.getDirector());
        movie.setDurationMinutes(dto.getDurationMinutes());
    }

    // Movie entity to MovieDTO
    public MovieDTO toDTO(Movie movie) {
        MovieDTO dto = new MovieDTO();
        dto.setId(movie.getId());
        dto.setTitle(movie.getTitle());
        dto.setDescription(movie.getDescription());
        dto.setReleaseDate(movie.getReleaseDate());
        dto.setDirector(movie.getDirector());
        dto.setDurationMinutes(movie.getDurationMinutes());
        return dto;
    }
}