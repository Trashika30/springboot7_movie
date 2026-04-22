package com.example.springboot7_movie.Repository;

import com.example.springboot7_movie.Entity.*;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BookingRepo extends JpaRepository<Booking,Integer> {
}
