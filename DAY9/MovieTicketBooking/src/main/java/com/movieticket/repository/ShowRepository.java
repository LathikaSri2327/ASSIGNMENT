package com.movieticket.repository;

import com.movieticket.model.Show;

import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

public class ShowRepository {
    private final Map<String, Show> store = new HashMap<>();

    public void save(Show show) { store.put(show.getShowId(), show); }

    public Optional<Show> findById(String showId) { return Optional.ofNullable(store.get(showId)); }

    public Collection<Show> findAll() { return store.values(); }

    public List<Show> findByMovieId(String movieId) {
        return store.values().stream()
                .filter(s -> s.getMovie().getMovieId().equals(movieId))
                .toList();
    }

    public List<Show> findByCity(String city) {
        return store.values().stream()
                .filter(s -> s.getTheatre().getCity().equalsIgnoreCase(city))
                .toList();
    }
}
