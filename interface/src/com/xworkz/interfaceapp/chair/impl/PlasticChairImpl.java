package com.xworkz.interfaceapp.chair.impl;

import com.xworkz.interfaceapp.chair.Chair;

public class PlasticChairImpl implements Chair {
    @Override
    public void sit() {
        System.out.println("Sitting on a light plastic chair");
    }

    @Override
    public void fold() {
        System.out.println("Folding the plastic chair easily");
    }

    @Override
    public void move() {
        System.out.println("Carrying the plastic chair to balcony");

    }
}
