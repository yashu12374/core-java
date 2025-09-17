package com.xworkz.interfaceapp.fridge.impl;

import com.xworkz.interfaceapp.fridge.Fridge;

public class DoubleDoorFridgeImpl implements Fridge {
    @Override
    public void brand() {
        System.out.println("Fridge brand is Samsung");
    }

    @Override
    public void color() {
        System.out.println("Red color");
    }

    @Override
    public void price() {
        System.out.println("Fridge price is 25000.00");
    }
}
