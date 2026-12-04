package com.movieticket.repository;

import com.movieticket.model.Movie;

import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

public class MovieRepository {
    private final Map<String, Movie> store = new HashMap<>();

    public void save(Movie movie) { store.put(movie.getMovieId(), movie); }

    public Optional<Movie> findById(String movieId) { return Optional.ofNullable(store.get(movieId)); }

    public Collection<Movie> findAll() { return store.values(); }

    public List<Movie> findByTitle(String title) {
        return store.values().stream()
                .filter(m -> m.getTitle().toLowerCase().contains(title.toLowerCase()))
                .toList();
    }

    public List<Movie> findByLanguage(String language) {
        return store.values().stream()
                .filter(m -> m.getLanguage().equalsIgnoreCase(language))
                .toList();
    }

    public List<Movie> findByGenre(String genre) {
        return store.values().stream()
                .filter(m -> m.getGenre().equalsIgnoreCase(genre))
                .toList();
    }
}
