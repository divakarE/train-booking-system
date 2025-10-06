package com.trainbooking.service;
import com.trainbooking.model.*;
public class BookingService {
    public boolean bookTicket(String username, String trainId, int seats){
        Train t = DataStore.trains.get(trainId);
        if(t==null) return false;
        synchronized(t){
            if(!t.reserveSeats(seats)) return false;
            Booking b = new Booking(username, trainId, seats);
            DataStore.bookings.put(b.getBookingId(), b);
            DataStore.saveAll();
            return true;
        }
    }
    public void viewUserBookings(String username){
        System.out.println("\n-- My Bookings --");
        for(Booking b : DataStore.bookings.values()){
            if(b.getUsername().equals(username)){
                System.out.printf("%s | Train: %s | Seats: %d\n", b.getBookingId(), b.getTrainId(), b.getSeats());
            }
        }
    }
    public void viewAllBookings(){
        System.out.println("\n-- All Bookings --");
        for(Booking b : DataStore.bookings.values()){
            System.out.printf("%s | User: %s | Train: %s | Seats: %d\n", b.getBookingId(), b.getUsername(), b.getTrainId(), b.getSeats());
        }
    }
    public boolean cancelBooking(String bookingId, String username){
        Booking b = DataStore.bookings.get(bookingId);
        if(b==null) return false;
        if(!b.getUsername().equals(username) && !username.equals("admin")) return false;
        Train t = DataStore.trains.get(b.getTrainId());
        if(t!=null){ t.releaseSeats(b.getSeats()); }
        DataStore.bookings.remove(bookingId);
        DataStore.saveAll();
        return true;
    }
}
