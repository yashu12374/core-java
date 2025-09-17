package com.xworkz.interfaceapp.bag.impl;

import com.xworkz.interfaceapp.bag.Bag;

public class TravelBagImpl implements Bag {
    @Override
    public void brand() {
        System.out.println("TravelBag is tumi");
    }

    @Override
    public void color() {
        System.out.println("Color is green,any color");
    }

    @Override
    public void carry() {
        System.out.println("Carry luggage");
    }
}
