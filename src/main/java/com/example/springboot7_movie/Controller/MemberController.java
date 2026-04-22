package com.example.springboot7_movie.Controller;


import com.example.springboot7_movie.Entity.Booking;
import com.example.springboot7_movie.Entity.Member;
import com.example.springboot7_movie.Service.MemberService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/member")
public class MemberController {
    @Autowired
    MemberService service;


    @PostMapping("/add")
    public Member addMember(@Valid @RequestBody Member member)
    {
        return  service.saveData(member);
    }

    @PostMapping("/addMulti")
    public List<Member> addMembers(@Valid  @RequestBody List<Member> members)
    {
        return  service.saveMulti(members);
    }

    @GetMapping("/all")
    public List<Member> allMember()
    {
        return service.showAllData();
    }

    @GetMapping("/search/{id}")
    public String searchMember(@PathVariable int id)
    {
        return service.searchById(id);
    }
    @PutMapping("/update")
    public Member updateMember(@RequestBody Member member)
    {
        return service.updateData(member);
    }

    @DeleteMapping("/delete/{id}")
    public String deleteMember(@PathVariable int id)
    {
        return service.deleteData(id);
    }

    @GetMapping("/seebookings/{id}")
    public List<Booking> seebooking(@PathVariable int id)
    {
        return service.getBookings(id);
    }




}


