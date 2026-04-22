package com.example.springboot7_movie.Entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.util.List;

@Entity
public class Booking {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int bookingId;
    @NotBlank
    private String bookingDate;
    @Min(1)
    private int noOfSeats;

    @Positive
    private double totalAmount;
    @NotNull
    private String bookingStatus;

    //in db we cant store objs so this join create a colum memberId
    // when an member obj is inserted it fetches its id and
    // stores in that column but as booking in java obj we can directly able to fetch member detail
    //if we directly use member_id alone relationship is lost

    @ManyToOne
    @JoinColumn(name="memberId")

    private Member member;

    @ManyToOne
    @JoinColumn(name="movieId")

    private Movie movie;


    public Booking(int noOfSeats, String bookingDate, double totalAmount, String bookingStatus, Member member, Movie movie) {

        this.noOfSeats = noOfSeats;
        this.bookingDate = bookingDate;
        this.totalAmount = totalAmount;
        this.bookingStatus = bookingStatus;
        this.member = member;
        this.movie = movie;

    }
    public Booking(int bookingId, int noOfSeats, String bookingDate, double totalAmount, String bookingStatus, Member member, Movie movie) {
        this.bookingId = bookingId;
        this.noOfSeats = noOfSeats;
        this.bookingDate = bookingDate;
        this.totalAmount = totalAmount;
        this.bookingStatus = bookingStatus;
        this.member = member;
        this.movie = movie;

    }

    public Booking() {

    }


    public int getNoOfSeats() {
        return noOfSeats;
    }

    public void setNoOfSeats(int noOfSeats) {
        this.noOfSeats = noOfSeats;
    }

    public int getBookingId() {
        return bookingId;
    }

    public void setBookingId(int bookingId) {
        this.bookingId = bookingId;
    }

    public String getBookingDate() {
        return bookingDate;
    }

    public void setBookingDate(String bookingDate) {
        this.bookingDate = bookingDate;
    }

    public double getTotalAmount() {
        return totalAmount;
    }

    public void setTotalAmount(double totalAmount) {
        this.totalAmount = totalAmount;
    }

    public String getBookingStatus() {
        return bookingStatus;
    }

    public void setBookingStatus(String bookingStatus) {
        this.bookingStatus = bookingStatus;
    }

    public Member getMember() {
        return member;
    }
    public void setMember(Member member) {
        this.member = member;
    }
   public Movie getMovie() {
        return movie;
   }
  public void setMovie(Movie movie) {
        this.movie = movie;
  }

  @Override

      public String toString() {
          return "Booking ID     : " + bookingId + "\n" +
                  "Booking Date   : " + bookingDate + "\n" +
                  "No Of Seats    : " + noOfSeats + "\n" +
                  "Total Amount   : " + totalAmount + "\n" +
                  "Booking Status : " + bookingStatus + "\n\n" +
                  "Member Details:\n" + member + "\n" +
                  "Movie Details:\n" + movie + "\n" +
                  "----------------------------";
      }



}
