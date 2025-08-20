package com.xworkz.laptop.lap;

public class Laptop {

    private String laptopName;

    public String getLaptopName(){
        return laptopName;
    }
    public void setLaptopName(String laptopName){
        this.laptopName = laptopName;
    }
    private String brand;

    public String getBrand(){
        return brand;
    }
    public void setBrand(String brand){
        this.brand = brand;
    }
    private String color;

    public String getColor(){
        return color;
    }
    public void setColor(String color){
        this.color = color;
    }
    private String storageCapacity;

    public String getStorageCapacity(){
        return storageCapacity;
    }
    public void setStorageCapacity(String storageCapacity){
        this.storageCapacity = storageCapacity;
    }
    private double price;

    public double getPrice(){
        return price;
    }
    public void setPrice(double price){
        this.price = price;
    }
}
