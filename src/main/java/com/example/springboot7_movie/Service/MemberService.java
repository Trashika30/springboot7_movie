package com.example.springboot7_movie.Service;

import com.example.springboot7_movie.Entity.Booking;
import com.example.springboot7_movie.Entity.Member;
import com.example.springboot7_movie.Repository.MemberRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;


@Service
public class MemberService {

    @Autowired
    MemberRepo repo;

    public Member saveData(Member member) {
       return repo.save(member);
    }


    public List<Member> showAllData() {
        return repo.findAll();
    }


    public String searchById(int id) {
        Member mem= repo.findById(id).orElse(null);
        if(mem==null) return "Member not found";
        else return mem.toString();
    }

    public Member updateData(Member member) {
        return repo.save(member);
    }


    public String deleteData(int id) {
        Member mem= repo.findById(id).orElse(null);
        if(mem==null) return "Member not found";
        else {
            repo.delete(mem);
            return "Member removed!";
        }
    }

    public List<Member> saveMulti(List<Member> members) {
        return repo.saveAll(members);
    }

    public List<Booking> getBookings(int id) {
        Member mem= repo.findById(id).orElse(null);
        if(mem==null) return new ArrayList<>();
        else return mem.getBookings();
    }
}
