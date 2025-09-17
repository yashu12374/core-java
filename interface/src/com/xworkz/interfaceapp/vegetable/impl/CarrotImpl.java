package com.xworkz.interfaceapp.vegetable.impl;

import com.xworkz.interfaceapp.vegetable.Vegetable;

public class CarrotImpl implements Vegetable {
    @Override
    public void fresh() {
        System.out.println("Carrot is fresh vegetable");
    }

    @Override
    public void grow() {
        System.out.println("Carrot grows underground in the soil");
    }

    @Override
    public void cook() {
        System.out.println("Carrot cook in salad");
    }
}
