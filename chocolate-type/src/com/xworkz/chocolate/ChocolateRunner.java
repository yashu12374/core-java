package com.xworkz.chocolate;

import com.xworkz.chocolate.choco.Chocolate;

public class ChocolateRunner {
    public static void main(String[] args) {
        System.out.println("main started");

        Chocolate chocolate = new Chocolate();
        chocolate.setChocolateName("Milky bar");
        chocolate.setBrand("Milk");
        chocolate.setQuantity(20);
        chocolate.setPrice(50.00);

        String chocolateName = chocolate.getChocolateName();
        String brand = chocolate.getBrand();
        int quantity = chocolate.getQuantity();
        double price = chocolate.getPrice();

        System.out.println("Chocolate name: "+chocolateName);
        System.out.println("Chocolate brand: "+brand);
        System.out.println("Chocolate quantity: "+quantity);
        System.out.println("Chocolate price: "+price);
        System.out.println("main ended");
    }
}
