package com.xworkz.interfaceapp.fridge.impl;

import com.xworkz.interfaceapp.fridge.Fridge;

public class MiniFridgeImpl implements Fridge {
    @Override
    public void brand() {
        System.out.println("Brand is LG");
    }

    @Override
    public void color() {
        System.out.println("Blue color");
    }

    @Override
    public void price() {
        System.out.println("Price is 15000.00");
    }
}
