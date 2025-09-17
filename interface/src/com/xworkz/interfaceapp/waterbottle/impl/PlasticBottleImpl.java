package com.xworkz.interfaceapp.waterbottle.impl;

import com.xworkz.interfaceapp.waterbottle.WaterBottle;

public class PlasticBottleImpl implements WaterBottle {
    @Override
    public void brand() {
        System.out.println("Plastic water bottle");
    }

    @Override
    public void color() {
        System.out.println("Light blue color");
    }

    @Override
    public void price() {
        System.out.println("Price is 150.00");
    }
}
