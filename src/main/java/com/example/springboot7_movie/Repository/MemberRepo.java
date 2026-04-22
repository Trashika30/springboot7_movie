package com.example.springboot7_movie.Repository;

import com.example.springboot7_movie.Entity.*;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MemberRepo extends JpaRepository<Member,Integer> {
}
