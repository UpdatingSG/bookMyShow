package com.bookmyshow.model;

import java.util.List;

import jakarta.persistence.Entity;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity(name = "users")
public class User extends BaseModel {
    private String email;
    private String password;
    private String name;
    private List<Booking> bookings;
}
