package com.xworkz.interfaceapp.shoes.impl;

import com.xworkz.interfaceapp.shoes.Shoes;

public class SportsShoesImpl implements Shoes {
    @Override
    public void wear() {
        System.out.println("Wearing sports shoes for running");
    }

    @Override
    public void walk() {
        System.out.println("Running fast on the track with sports shoes");
    }

    @Override
    public void clean() {
        System.out.println("Cleaning sports with a brush");
    }
}
