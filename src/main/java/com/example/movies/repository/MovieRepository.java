package com.example.movies.repository;

import com.example.movies.entity.Movie;
import org.springframework.data.repository.ListCrudRepository;

import java.util.List;

public interface MovieRepository extends ListCrudRepository<Movie, Long> {
    List<Movie> findByTitleContainingIgnoreCase(String title);
}