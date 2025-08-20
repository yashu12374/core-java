package com.xworkz.chocolate.choco;

public class Chocolate {

    private String chocolateName;
    public String getChocolateName(){
        return chocolateName;
    }
    public void setChocolateName(String chocolateName){
        this.chocolateName = chocolateName;
    }
    private String brand;
    public String getBrand(){
        return brand;
    }
    public void setBrand(String brand){
        this.brand = brand;
    }
    private int quantity;
    public int getQuantity(){
        return quantity;
    }
    public void setQuantity(int quantity){
        this.quantity = quantity;
    }
    private double price;
    public double getPrice(){
        return price;
    }
    public void setPrice(double price){
        this.price = price;
    }
}
