package com.xworkz.interfaceapp.bird.impl;

import com.xworkz.interfaceapp.bird.Bird;

public class ParrotImpl implements Bird {
    @Override
    public void fly() {
        System.out.println("Parrot is flying in the sky");
    }

    @Override
    public void eat() {
        System.out.println("Parrot is eating fruits and seeds");
    }

    @Override
    public void sing() {
        System.out.println("Parrot is singing and mimicking sounds");
    }
}
