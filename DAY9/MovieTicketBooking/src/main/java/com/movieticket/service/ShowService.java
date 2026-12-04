package com.movieticket.service;

import com.movieticket.enums.SeatType;
import com.movieticket.model.Movie;
import com.movieticket.model.Screen;
import com.movieticket.model.Show;
import com.movieticket.model.Theatre;
import com.movieticket.repository.ShowRepository;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

public class ShowService {
    private final ShowRepository showRepository;

    public ShowService(ShowRepository showRepository) {
        this.showRepository = showRepository;
    }

    public Show createShow(Movie movie, Screen screen, Theatre theatre,
                           LocalDateTime startTime, Map<SeatType, BigDecimal> pricing) {
        Show show = new Show(movie, screen, theatre, startTime, pricing);
        showRepository.save(show);
        System.out.println("  Created show: " + show);
        return show;
    }

    public List<Show> getShowsByMovie(Movie movie) {
        return showRepository.findByMovieId(movie.getMovieId());
    }

    public List<Show> getShowsByCity(String city) {
        return showRepository.findByCity(city);
    }

    public List<Show> getAllShows() {
        return showRepository.findAll().stream().toList();
    }
}
