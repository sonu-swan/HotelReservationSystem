
import java.util.*;
public class ReservationManager{
 private java.util.List<Room> rooms=new ArrayList<>();
 public ReservationManager(){
  rooms.add(new Room(101,"Standard",1500));
  rooms.add(new Room(201,"Deluxe",3000));
  rooms.add(new Room(301,"Suite",5000));
 }
 public String book(String name,String type){
   for(Room r:rooms){
     if(r.available && r.type.equalsIgnoreCase(type)){
       r.available=false;
       return "Booking Confirmed\nName: "+name+"\nRoom: "+r.no+"\nType: "+r.type+"\nAmount: ₹"+r.price;
     }
   }
   return "No "+type+" room available.";
 }
}
