package com.xworkz.interfaceapp.car.impl;

import com.xworkz.interfaceapp.car.Car;

public class SuzukiCarImpl implements Car {
    @Override
    public void start() {
        System.out.println("Suzuki car is start");
    }

    @Override
    public void stop() {
        System.out.println("Car is stop");

    }

    @Override
    public void brake() {
        System.out.println("Suzuki car brake is gently for comfort");
    }
}
