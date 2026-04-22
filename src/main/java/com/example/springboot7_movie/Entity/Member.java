package com.example.springboot7_movie.Entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.util.List;

@Entity
public class Member {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int memberId;
    @NotBlank
    private String name;
    @Email
    private String email;
    private Long mobileNo;
    @NotBlank
    private String city;
    @Size(min = 3, max = 16)
    private String password;

    @OneToMany(mappedBy = "member") //goes to target class Bookings and serach for field member ...and takes member_id
    private List<Booking> bookings;//and hibernate creates a sql select*from bookings where memberid=particularobj id; and stored all in list


    public Member(int id){
        this.memberId = id;
    }

    public Member() {}
    public Member( String name, String email, Long mobileNo, String city, String password) {

        this.name = name;
        this.email = email;
        this.mobileNo = mobileNo;
        this.city = city;
        this.password = password;
    }
    public Member(int memberId, String name, String email, Long mobileNo, String city, String password) {
        this.memberId = memberId;
        this.name = name;
        this.email = email;
        this.mobileNo = mobileNo;
        this.city = city;
        this.password = password;
    }

    public int getMemberId() {
        return memberId;
    }

    public void setMemberId(int memberId) {
        this.memberId = memberId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public Long getMobileNo() {
        return mobileNo;
    }

    public void setMobileNo(Long mobileNo) {
        this.mobileNo = mobileNo;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
    public List<Booking> getBookings() {
        return bookings;
    }

    public void setBookings(List<Booking> bookings) {
        this.bookings = bookings;
    }

    @Override
    public String toString() {
        return "Member ID : " + memberId + "\n" +
                "Name      : " + name + "\n" +
                "Email     : " + email + "\n" +
                "Mobile No : " + mobileNo + "\n" +
                "City      : " + city + "\n" +
                "----------------------------";
    }


}
