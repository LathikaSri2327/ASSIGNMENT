package com.movieticket.model;

import java.util.UUID;

public class Movie {
    private final String movieId;
    private final String title;
    private final String language;
    private final String genre;
    private final int durationMinutes;

    public Movie(String title, String language, String genre, int durationMinutes) {
        this.movieId = UUID.randomUUID().toString();
        this.title = title;
        this.language = language;
        this.genre = genre;
        this.durationMinutes = durationMinutes;
    }

    public String getMovieId() { return movieId; }
    public String getTitle() { return title; }
    public String getLanguage() { return language; }
    public String getGenre() { return genre; }
    public int getDurationMinutes() { return durationMinutes; }

    @Override
    public String toString() {
        return "Movie{title='" + title + "', language='" + language + "', genre='" + genre + "', duration=" + durationMinutes + "min}";
    }
}
