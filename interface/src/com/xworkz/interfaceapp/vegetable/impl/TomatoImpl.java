package com.xworkz.interfaceapp.vegetable.impl;

import com.xworkz.interfaceapp.vegetable.Vegetable;

public class TomatoImpl implements Vegetable {
    @Override
    public void fresh() {
        System.out.println("Tomato is fresh vegetable");
    }

    @Override
    public void grow() {
        System.out.println("Tomato grow on small plants with green stems");
    }

    @Override
    public void cook() {
        System.out.println("Tomato cook in tomatobath");
    }
}
