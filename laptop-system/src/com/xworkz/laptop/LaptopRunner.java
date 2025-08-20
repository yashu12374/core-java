package com.xworkz.laptop;

import com.xworkz.laptop.lap.Laptop;

public class LaptopRunner {
    public static void main(String[] args) {
        System.out.println("main started");

        Laptop laptop = new Laptop();
        laptop.setLaptopName("HP");
        laptop.setBrand("HP");
        laptop.setColor("Black");
        laptop.setStorageCapacity("512 gb");
        laptop.setPrice(45000.00);

        String laptopName = laptop.getLaptopName();
        String brand = laptop.getBrand();
        String color = laptop.getColor();
        String storageCapacity = laptop.getStorageCapacity();
        double price = laptop.getPrice();

        System.out.println("Laptop name: "+laptopName);
        System.out.println("Laptop brand: "+brand);
        System.out.println("Laptop color: "+color);
        System.out.println("Laptop storage capacity: "+storageCapacity);
        System.out.println("Laptop price: "+price);
        System.out.println("main ended");
    }
}
