package com.xworkz.interfaceapp.flower.impl;

import com.xworkz.interfaceapp.flower.Flower;

public class RoseImpl implements Flower {
    @Override
    public void bloom() {
        System.out.println("The Rose is blooming beautifully");
    }

    @Override
    public void fragrance() {
        System.out.println("The Rose spreads a sweet fragrance");
    }

    @Override
    public void wither() {
        System.out.println("The Rose withers after a few days");
    }
}
