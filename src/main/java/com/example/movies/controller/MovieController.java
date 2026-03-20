package com.example.movies.controller;

import com.example.movies.dto.CreateMovieDTO;
import com.example.movies.dto.UpdateMovieDTO;
import com.example.movies.service.MovieService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;


// Handles HTTP requests for movie CRUD operations
@Controller
@RequestMapping("/movies")
public class MovieController {

    private final MovieService movieService;

    public MovieController(MovieService movieService) {
        this.movieService = movieService;
    }

    // List all movies
    @GetMapping
    public String listMovies(Model model) {
        model.addAttribute("movies", movieService.getAllMovies());
        return "movies/list";
    }

    // Show create form
    @GetMapping("/new")
    public String showCreateForm(Model model) {
        model.addAttribute("movie", new CreateMovieDTO());
        return "movies/create";
    }

    // Create new movie
    @PostMapping
    public String createMovie(@Valid @ModelAttribute("movie") CreateMovieDTO dto,
                              BindingResult result) {
        if (result.hasErrors()) {
            return "movies/create";
        }
        movieService.createMovie(dto);
        return "redirect:/movies";
    }

    // Show edit form
    @GetMapping("/{id}/edit")
    public String showEditForm(@PathVariable Long id, Model model) {
        model.addAttribute("movie", movieService.getMovieById(id));
        model.addAttribute("id", id);
        return "movies/edit";
    }

    // Update movie
    @PostMapping("/{id}/edit")
    public String updateMovie(@PathVariable Long id,
                              @Valid @ModelAttribute("movie") UpdateMovieDTO dto,
                              BindingResult result) {
        if (result.hasErrors()) {
            return "movies/edit";
        }
        movieService.updateMovie(id, dto);
        return "redirect:/movies";
    }

    // Delete movie
    @PostMapping("/{id}/delete")
    public String deleteMovie(@PathVariable Long id) {
        movieService.deleteMovie(id);
        return "redirect:/movies";
    }
}