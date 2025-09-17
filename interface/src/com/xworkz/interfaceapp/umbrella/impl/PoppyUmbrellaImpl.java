package com.xworkz.interfaceapp.umbrella.impl;

import com.xworkz.interfaceapp.umbrella.Umbrella;

public class PoppyUmbrellaImpl implements Umbrella {
    @Override
    public void brand() {
        System.out.println("Umbrella Poppy");
    }

    @Override
    public void color() {
        System.out.println("Umbrella color red");
    }

    @Override
    public void price() {
        System.out.println("Umbrella price 350.00");
    }
}
