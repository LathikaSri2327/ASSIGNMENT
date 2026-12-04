package com.movieticket.service;

import com.movieticket.model.Screen;
import com.movieticket.model.Seat;
import com.movieticket.model.Theatre;
import com.movieticket.repository.TheatreRepository;

import java.util.Collection;
import java.util.List;

public class TheatreService {
    private final TheatreRepository theatreRepository;

    public TheatreService(TheatreRepository theatreRepository) {
        this.theatreRepository = theatreRepository;
    }

    public Theatre addTheatre(String name, String city) {
        Theatre theatre = new Theatre(name, city);
        theatreRepository.save(theatre);
        System.out.println("  Added theatre: " + theatre);
        return theatre;
    }

    public Screen addScreen(Theatre theatre, int screenNumber) {
        Screen screen = new Screen(screenNumber);
        theatre.addScreen(screen);
        System.out.println("  Added screen " + screenNumber + " to " + theatre.getName());
        return screen;
    }

    public void addSeat(Screen screen, Seat seat) {
        screen.addSeat(seat);
    }

    public List<Theatre> getTheatresByCity(String city) { return theatreRepository.findByCity(city); }
    public Collection<Theatre> getAllTheatres() { return theatreRepository.findAll(); }
}
