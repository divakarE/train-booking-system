package com.trainbooking.service;
import com.trainbooking.model.*;
public class TrainService {
    public void listTrains(){
        System.out.println("\n-- Trains --");
        for(Train t : DataStore.trains.values()){
            System.out.printf("%s | %s | %s -> %s | Avail: %d | Fare: %.2f\n", t.getTrainId(), t.getName(), t.getFrom(), t.getTo(), t.getAvailableSeats(), t.getFarePerSeat());
        }
    }
    public void searchTrains(String from, String to){
        System.out.println("\n-- Search Results --");
        for(Train t : DataStore.trains.values()){
            if(t.getFrom().equalsIgnoreCase(from) && t.getTo().equalsIgnoreCase(to)){
                System.out.printf("%s | %s | Avail: %d | Fare: %.2f\n", t.getTrainId(), t.getName(), t.getAvailableSeats(), t.getFarePerSeat());
            }
        }
    }
    public boolean addTrain(String id, String name, String from, String to, int seats, double fare){
        if(DataStore.trains.containsKey(id)) return false;
        DataStore.trains.put(id, new Train(id,name,from,to,seats,fare));
        DataStore.saveAll();
        return true;
    }
    public boolean removeTrain(String id){
        // don't remove if bookings exist for train
        for(Booking b : DataStore.bookings.values()){
            if(b.getTrainId().equals(id)) return false;
        }
        if(DataStore.trains.remove(id)!=null){ DataStore.saveAll(); return true; }
        return false;
    }
    public Train getTrainById(String id){ return DataStore.trains.get(id); }
}
