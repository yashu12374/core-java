package com.xworkz.interfaceapp.car.impl;

import com.xworkz.interfaceapp.car.Car;

public class MahindraCarImpl implements Car {
    @Override
    public void start() {
        System.out.println("Mahindra car is start");
    }

    @Override
    public void stop() {
        System.out.println("Mahindra car is stop");
    }

    @Override
    public void brake() {
        System.out.println("Mahindra car brake is comfort");
    }
}
