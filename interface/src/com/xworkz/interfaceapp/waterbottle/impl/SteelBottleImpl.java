package com.xworkz.interfaceapp.waterbottle.impl;

import com.xworkz.interfaceapp.waterbottle.WaterBottle;

public class SteelBottleImpl implements WaterBottle {
    @Override
    public void brand() {
        System.out.println("Steel water bottle");
    }

    @Override
    public void color() {
        System.out.println("Blue color");
    }

    @Override
    public void price() {
        System.out.println("Price is 300.00");
    }
}
