package com.xworkz.interfaceapp.vehicle.impl;

import com.xworkz.interfaceapp.vehicle.Vehicle;

public class CarImpl implements Vehicle {
    @Override
    public void start() {
        System.out.println("Car is started");
    }

    @Override
    public void stop() {
        System.out.println("Car is stop");
    }

    @Override
    public void fuel() {
        System.out.println("Car is refueling");
    }
}
