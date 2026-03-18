package com.example.movies.controller;

import com.example.movies.dto.MovieDTO;
import com.example.movies.service.MovieService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;
import static org.mockito.Mockito.*;

@WebMvcTest(MovieController.class)
class MovieControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private MovieService movieService;

    @Test
    void listMovies_shouldReturnListView() throws Exception {
        when(movieService.getAllMovies()).thenReturn(List.of(new MovieDTO()));

        mockMvc.perform(get("/movies"))
                .andExpect(status().isOk())
                .andExpect(view().name("movies/list"))
                .andExpect(model().attributeExists("movies"));
    }
    @Test
    void showCreateForm_shouldReturnCreateView() throws Exception {
        mockMvc.perform(get("/movies/new"))
                .andExpect(status().isOk())
                .andExpect(view().name("movies/create"))
                .andExpect(model().attributeExists("movie"));
    }
    @Test
    void showEditForm_shouldReturnEditView() throws Exception {
        MovieDTO movieDTO = new MovieDTO();
        when(movieService.getMovieById(1L)).thenReturn(movieDTO);

        mockMvc.perform(get("/movies/1/edit"))
                .andExpect(status().isOk())
                .andExpect(view().name("movies/edit"))
                .andExpect(model().attributeExists("movie"));
    }
}