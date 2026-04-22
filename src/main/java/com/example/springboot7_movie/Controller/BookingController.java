package com.example.springboot7_movie.Controller;


import com.example.springboot7_movie.Entity.Booking;
import com.example.springboot7_movie.Service.BookingService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/booking")
public class BookingController
{

    @Autowired
    BookingService service;

   @PostMapping("/add")
    public Booking addBooking(@Valid @RequestBody Booking booking)
    {
        return service.saveData(booking);
    }

    @GetMapping("/all")
    public List<Booking> getAllBookings()
    {
        return service.showAllData();
    }

    @GetMapping("/search/{id}")
    public String searchBooking(@PathVariable int id)
    {
        return service.searchById(id);
    }

    @DeleteMapping("/delete/{id}")
    public String deleteBooking(@PathVariable int id)
    {
        return service.deleteData(id);
    }

}
