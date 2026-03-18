package com.example.movies.mapper;

import com.example.movies.dto.CreateMovieDTO;
import com.example.movies.entity.Movie;
import org.junit.jupiter.api.Test;
import com.example.movies.dto.MovieDTO;
import com.example.movies.dto.UpdateMovieDTO;


import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

class MovieMapperTest {

    private final MovieMapper mapper = new MovieMapper();

    @Test
    void toEntity_shouldMapCreateDTOToMovie() {
        CreateMovieDTO dto = new CreateMovieDTO();
        dto.setTitle("Test Movie");
        dto.setDescription("Test Description");
        dto.setReleaseDate(LocalDate.of(2020, 1, 1));
        dto.setDirector("Test Director");
        dto.setDurationMinutes(120);

        Movie movie = mapper.toEntity(dto);

        assertEquals("Test Movie", movie.getTitle());
        assertEquals("Test Description", movie.getDescription());
        assertEquals(LocalDate.of(2020, 1, 1), movie.getReleaseDate());
        assertEquals("Test Director", movie.getDirector());
        assertEquals(120, movie.getDurationMinutes());
    }
    @Test
    void toDTO_shouldMapMovieToDTO() {
        Movie movie = new Movie();
        movie.setId(1L);
        movie.setTitle("Test Movie");
        movie.setDescription("Test Description");
        movie.setReleaseDate(LocalDate.of(2020, 1, 1));
        movie.setDirector("Test Director");
        movie.setDurationMinutes(120);

        MovieDTO dto = mapper.toDTO(movie);

        assertEquals(1L, dto.getId());
        assertEquals("Test Movie", dto.getTitle());
        assertEquals("Test Description", dto.getDescription());
        assertEquals(LocalDate.of(2020, 1, 1), dto.getReleaseDate());
        assertEquals("Test Director", dto.getDirector());
        assertEquals(120, dto.getDurationMinutes());
    }
    @Test
    void updateEntity_shouldUpdateMovieFromDTO() {
        Movie movie = new Movie();
        movie.setTitle("Old Title");

        UpdateMovieDTO dto = new UpdateMovieDTO();
        dto.setTitle("New Title");
        dto.setDescription("New Description");
        dto.setReleaseDate(LocalDate.of(2021, 6, 1));
        dto.setDirector("New Director");
        dto.setDurationMinutes(90);

        mapper.updateEntity(dto, movie);

        assertEquals("New Title", movie.getTitle());
        assertEquals("New Description", movie.getDescription());
        assertEquals(LocalDate.of(2021, 6, 1), movie.getReleaseDate());
        assertEquals("New Director", movie.getDirector());
        assertEquals(90, movie.getDurationMinutes());
    }
}