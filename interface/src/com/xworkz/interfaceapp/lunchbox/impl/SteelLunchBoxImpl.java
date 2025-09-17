package com.xworkz.interfaceapp.lunchbox.impl;

import com.xworkz.interfaceapp.lunchbox.LunchBox;

public class SteelLunchBoxImpl implements LunchBox {
    @Override
    public void packFood() {
        System.out.println("Packing food inside the SteelLunchBox");
    }

    @Override
    public void openBox() {
        System.out.println("Opening the SteelLunchBox");
    }

    @Override
    public void cleanBox() {
        System.out.println("Cleaning the SteelLunchBox");
    }
}
