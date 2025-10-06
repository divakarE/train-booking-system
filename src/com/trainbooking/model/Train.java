package com.trainbooking.model;
import java.io.Serializable;

public class Train implements Serializable {
    private String trainId;
    private String name;
    private String from;
    private String to;
    private int totalSeats;
    private int availableSeats;
    private double farePerSeat;

    public Train(String trainId, String name, String from, String to, int totalSeats, double farePerSeat){
        this.trainId=trainId; this.name=name; this.from=from; this.to=to; this.totalSeats=totalSeats; this.availableSeats=totalSeats; this.farePerSeat=farePerSeat;
    }
    public String getTrainId(){ return trainId; }
    public String getName(){ return name; }
    public String getFrom(){ return from; }
    public String getTo(){ return to; }
    public int getAvailableSeats(){ return availableSeats; }
    public int getTotalSeats(){ return totalSeats; }
    public double getFarePerSeat(){ return farePerSeat; }
    public boolean reserveSeats(int n){
        if(n<=availableSeats){ availableSeats -= n; return true; } return false;
    }
    public void releaseSeats(int n){ availableSeats += n; if(availableSeats>totalSeats) availableSeats=totalSeats; }
}
