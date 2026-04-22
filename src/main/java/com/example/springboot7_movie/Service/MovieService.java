package com.example.springboot7_movie.Service;

import com.example.springboot7_movie.Entity.Member;
import com.example.springboot7_movie.Entity.Movie;
import com.example.springboot7_movie.Repository.MovieRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MovieService {

    @Autowired
    MovieRepo repo;

    public Movie saveData(Movie movie) {
        return repo.save(movie);
    }


    public List<Movie> showAllData() {
        return repo.findAll();
    }


    public String searchById(int id) {
        Movie m=repo.findById(id).orElse(null);
        if(m!=null)return m.toString();
        else return "No such movie";
    }

    public Movie updateData(Movie movie) {
        return  repo.save(movie);
    }


    public String deleteData(int id) {
        Movie m=repo.findById(id).orElse(null);
        if(m!=null){
            repo.delete(m);
            return "Deleted movie";
        }
        else return "No such movie";
    }

}
