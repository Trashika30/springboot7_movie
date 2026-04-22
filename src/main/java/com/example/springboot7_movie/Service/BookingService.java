package com.example.springboot7_movie.Service;

import com.example.springboot7_movie.Entity.Booking;
import com.example.springboot7_movie.Entity.Member;
import com.example.springboot7_movie.Entity.Movie;
import com.example.springboot7_movie.Repository.BookingRepo;
import com.example.springboot7_movie.Repository.MemberRepo;
import com.example.springboot7_movie.Repository.MovieRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BookingService {

    @Autowired
    BookingRepo repo;

    @Autowired
    MovieRepo movieRepo;
    @Autowired
    MemberRepo memberRepo;




    public Booking saveData(Booking booking) {

        return repo.save(booking);
    }


    public List<Booking> showAllData() {
        return repo.findAll();
    }


    public String searchById(int id) {
         Booking b=repo.findById(id).orElse(null);
         if(b==null){return "Booking not found";}
         Member m=memberRepo.findById(b.getMember().getMemberId()).orElse(null);
         b.setMember(m);
         Movie m1=movieRepo.findById(b.getMovie().getMovieId()).orElse(null);
         b.setMovie(m1);
         return b.toString();

    }

    public String deleteData(int id) {
        Booking booking = repo.findById(id).orElse(null);
        if (booking != null) {
            repo.delete(booking);
            return "Booking cancelled";
        }
        return "Booking not found";
    }
}
