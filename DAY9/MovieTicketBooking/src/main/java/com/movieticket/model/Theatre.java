package com.movieticket.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.UUID;

public class Theatre {
    private final String theatreId;
    private final String name;
    private final String city;
    private final List<Screen> screens;

    public Theatre(String name, String city) {
        this.theatreId = UUID.randomUUID().toString();
        this.name = name;
        this.city = city;
        this.screens = new ArrayList<>();
    }

    public void addScreen(Screen screen) { screens.add(screen); }

    public String getTheatreId() { return theatreId; }
    public String getName() { return name; }
    public String getCity() { return city; }
    public List<Screen> getScreens() { return Collections.unmodifiableList(screens); }

    @Override
    public String toString() {
        return "Theatre{name='" + name + "', city='" + city + "', screens=" + screens.size() + "}";
    }
}
