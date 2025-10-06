package com.trainbooking.service;
import com.trainbooking.model.*;
import java.util.*;
import java.io.*;

public class DataStore {
    public static Map<String,User> users = new HashMap<>();
    public static Map<String,Train> trains = new HashMap<>();
    public static Map<String,Booking> bookings = new HashMap<>();
    private static final String DATA_DIR = "data";

    public static void init(){
        try { new File(DATA_DIR).mkdirs(); } catch(Exception e){}
        loadObject("users.ser", users);
        loadObject("trains.ser", trains);
        loadObject("bookings.ser", bookings);
        // ensure admin exists
        if(!users.containsKey("admin")){
            users.put("admin", new User("admin","Administrator","admin123", true));
        }
        if(trains.isEmpty()){
            // sample trains
            addSampleTrains();
        }
    }

    @SuppressWarnings("unchecked")
    private static <T> void loadObject(String file, Map<String,T> map){
        File f = new File(DATA_DIR+File.separator+file);
        if(!f.exists()) return;
        try(ObjectInputStream ois = new ObjectInputStream(new FileInputStream(f))){
            Object obj = ois.readObject();
            if(obj instanceof Map){
                map.putAll((Map<String,T>)obj);
            }
        } catch(Exception e){ System.out.println("Warning: could not load " + file); }
    }

    public static void saveAll(){
        saveObject("users.ser", users);
        saveObject("trains.ser", trains);
        saveObject("bookings.ser", bookings);
    }

    private static void saveObject(String file, Object obj){
        try(ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(DATA_DIR+File.separator+file))){
            oos.writeObject(obj);
        } catch(Exception e){ System.out.println("Warning: could not save " + file); }
    }

    private static void addSampleTrains(){
        trains.put("T100", new Train("T100","Express A","Chennai","Bengaluru",100,250.0));
        trains.put("T200", new Train("T200","Express B","Coimbatore","Chennai",80,300.0));
        trains.put("T300", new Train("T300","InterCity","Madurai","Trichy",60,180.0));
        trains.put("T400", new Train("T400","divaExpress","karaikudi","chennai",110,200.0));
        trains.put("T500", new Train("T500","edwinSf","kanyakumari","trichy",160,400.0));
    }
}
