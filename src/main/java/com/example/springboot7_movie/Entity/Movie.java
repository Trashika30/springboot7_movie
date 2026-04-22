package com.example.springboot7_movie.Entity;


import jakarta.persistence.*;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;

import java.util.List;

@Entity
public class Movie {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int movieId;
    @NotBlank(message = "Movie name cannot be empty")
    private String movieName;
    @NotBlank (message = "Language should be mentioned")
    private String language;
    private String genre;
    @DecimalMin(value="1.0" ,message = "Duration must be minium 1 hr")
    private double duration;
    @Positive
    private double ticketPrice;

    @OneToMany(mappedBy = "movie")
    private List<Booking> bookings;

    public Movie(){}

    public Movie(int id){
        this.movieId = id;
    }

    public Movie( String movieName, String language, String genre, double duration, double ticketPrice) {

        this.movieName = movieName;
        this.language = language;
        this.genre = genre;
        this.duration = duration;
    }

    public Movie(int movieId, String movieName, String language, String genre, double duration, double ticketPrice) {
        this.movieId = movieId;
        this.movieName = movieName;
        this.language = language;
        this.genre = genre;
        this.duration = duration;
    }

    public void setBookings(List<Booking> bookings) {
        this.bookings = bookings;
    }
    public List<Booking> getBookings() {
        return bookings;
    }

    public int getMovieId() {
        return movieId;
    }

    public void setMovieId(int movieId) {
        this.movieId = movieId;
    }

    public String getMovieName() {
        return movieName;
    }

    public void setMovieName(String movieName) {
        this.movieName = movieName;
    }

    public String getLanguage() {
        return language;
    }

    public void setLanguage(String language) {
        this.language = language;
    }

    public String getGenre() {
        return genre;
    }

    public void setGenre(String genre) {
        this.genre = genre;
    }

    public double getDuration() {
        return duration;
    }

    public void setDuration(double duration) {
        this.duration = duration;
    }

    public double getTicketPrice() {
        return ticketPrice;
    }

    public void setTicketPrice(double ticketPrice) {
        this.ticketPrice = ticketPrice;
    }

    @Override
    public String toString() {
        return "Movie ID     : " + movieId + "\n" +
                "Movie Name   : " + movieName + "\n" +
                "Language     : " + language + "\n" +
                "Genre        : " + genre + "\n" +
                "Duration     : " + duration + " hrs\n" +
                "Ticket Price : " + ticketPrice + "\n" +
                "----------------------------";
    }
}
