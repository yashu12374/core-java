package com.xworkz.hotelapp.hotel;

public class Hotel {

   private int hotelId;

   public int getHotelId(){
       return hotelId;
   }
   public void setHotelId(int hotelId){
       this.hotelId = hotelId;
   }
   private String hotelName;

   public String getHotelName(){
       return hotelName;
   }
   public void setHotelName(String hotelName){
       this.hotelName = hotelName;
   }
   private String hotelLocation;

   public String getHotelLocation(){
       return hotelLocation;
   }
   public void setHotelLocation(String hotelLocation){
       this.hotelLocation = hotelLocation;
   }
   private String hotelType;

   public String getHotelType(){
       return hotelType;
   }
   public void setHotelType(String hotelType){
       this.hotelType = hotelType;
   }
   private int noOfWorkers;

   public int getNoOfWorkers(){
       return  noOfWorkers;
   }
   public void setNoOfWorkers(int noOfWorkers){
       this.noOfWorkers = noOfWorkers;
   }
}
