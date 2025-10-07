package com.bookmyshow.model;

import java.util.List;

import jakarta.persistence.Entity;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
public class Booking extends BaseModel {
    private String bookingNumber;
    private User user;
    private Show show;
    private List<ShowSeat> showSeats;
    private BookingStatus bookingStatus;
    private List<Payment> payments;
    private int amount;
}
