package com.xworkz.juiceapp.juice;

public class JuiceShop {

   private String shopName;

   public String getShopName(){
       return shopName;
   }
   public void setShopName(String shopName){
       this.shopName = shopName;
   }
   private int noOfJuice;

   public int getNoOfJuice(){
       return noOfJuice;
   }
   public void setNoOfJuice(int noOfJuice){
       this.noOfJuice = noOfJuice;
   }
   private String shopLocation;

   public String getShopLocation(){
       return shopLocation;
   }
   public void setShopLocation(String shopLocation){
       this.shopLocation = shopLocation;
   }
   private String juiceNames;

   public String getJuiceNames(){
       return juiceNames;
   }
   public void setJuiceNames(String juiceNames){
       this.juiceNames = juiceNames;
   }
   private double juicePrice;

   public double getJuicePrice(){
       return juicePrice;
   }
   public void setJuicePrice(double juicePrice){
       this.juicePrice = juicePrice;
   }
}
