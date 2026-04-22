package com.example.springboot7_movie.Controller;


import com.example.springboot7_movie.Entity.*;
import com.example.springboot7_movie.Service.MovieService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/movie")
public class MovieController {
    @Autowired
    MovieService service;



    @PostMapping("/add")
    public Movie addMovie(@Valid @RequestBody Movie movie)
    {
        return  service.saveData(movie);
    }

    @GetMapping("/all")
    public List<Movie> allMovies()
    {
        return service.showAllData();
    }

    @GetMapping("/search/{id}")
    public String searchMovie(@PathVariable int id)
    {
        return service.searchById(id);
    }
    @PutMapping("/update")
    public Movie updateMovie(@RequestBody Movie movie)
    {
        return service.updateData(movie);
    }

    @DeleteMapping("/delete/{id}")
    public String deleteMovie(@PathVariable int id)
    {
        return service.deleteData(id);
    }


}
