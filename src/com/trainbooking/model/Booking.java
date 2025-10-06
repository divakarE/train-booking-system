package com.trainbooking.model;
import java.io.Serializable;
import java.util.UUID;

public class Booking implements Serializable {
    private String bookingId;
    private String username;
    private String trainId;
    private int seats;

    public Booking(String username, String trainId, int seats){
        this.bookingId = UUID.randomUUID().toString().substring(0,8);
        this.username = username; this.trainId = trainId; this.seats = seats;
    }
    public String getBookingId(){ return bookingId; }
    public String getUsername(){ return username; }
    public String getTrainId(){ return trainId; }
    public int getSeats(){ return seats; }
}
