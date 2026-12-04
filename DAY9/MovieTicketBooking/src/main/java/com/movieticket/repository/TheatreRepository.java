package com.movieticket.repository;

import com.movieticket.model.Theatre;

import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

public class TheatreRepository {
    private final Map<String, Theatre> store = new HashMap<>();

    public void save(Theatre theatre) { store.put(theatre.getTheatreId(), theatre); }

    public Optional<Theatre> findById(String theatreId) { return Optional.ofNullable(store.get(theatreId)); }

    public Collection<Theatre> findAll() { return store.values(); }

    public List<Theatre> findByCity(String city) {
        return store.values().stream()
                .filter(t -> t.getCity().equalsIgnoreCase(city))
                .toList();
    }
}
