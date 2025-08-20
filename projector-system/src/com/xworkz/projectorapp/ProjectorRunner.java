package com.xworkz.projectorapp;

import com.xworkz.projectorapp.projector.Projector;

public class ProjectorRunner {
    public static void main(String[] args) {
        System.out.println("main started");
        Projector projector = new Projector();
        projector.setProjectorName("Epson EB-E01 XGA 3LCD Projector");
        projector.setBrand("Epson");
        projector.setColor("White");
        projector.setPrice(28000.00);

        String projectorName = projector.getProjectorName();
        String brand = projector.getBrand();
        String color = projector.getColor();
        double price = projector.getPrice();

        System.out.println("Projector name: "+projectorName);
        System.out.println("Projector brand: "+brand);
        System.out.println("Projector color: "+color);
        System.out.println("Projector price: "+price);
        System.out.println("main ended");
    }
}
