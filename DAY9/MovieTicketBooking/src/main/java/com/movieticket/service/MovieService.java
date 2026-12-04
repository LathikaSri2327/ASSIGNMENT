package com.movieticket.service;

import com.movieticket.model.Movie;
import com.movieticket.repository.MovieRepository;

import java.util.Collection;
import java.util.List;

public class MovieService {
    private final MovieRepository movieRepository;

    public MovieService(MovieRepository movieRepository) {
        this.movieRepository = movieRepository;
    }

    public Movie addMovie(String title, String language, String genre, int durationMinutes) {
        Movie movie = new Movie(title, language, genre, durationMinutes);
        movieRepository.save(movie);
        System.out.println("  Added movie: " + movie);
        return movie;
    }

    public List<Movie> searchByTitle(String title) { return movieRepository.findByTitle(title); }
    public List<Movie> searchByLanguage(String language) { return movieRepository.findByLanguage(language); }
    public List<Movie> searchByGenre(String genre) { return movieRepository.findByGenre(genre); }
    public Collection<Movie> getAllMovies() { return movieRepository.findAll(); }
}
