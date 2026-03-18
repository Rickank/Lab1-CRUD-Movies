package com.example.movies.mapper;

import com.example.movies.dto.CreateMovieDTO;
import com.example.movies.entity.Movie;
import org.junit.jupiter.api.Test;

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
}