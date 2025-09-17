package com.xworkz.interfaceapp.vehicle;

import com.xworkz.interfaceapp.vehicle.impl.CarImpl;

public class VehicleRunner {

    public static void main(String[] args) {

        Vehicle vehicle = new CarImpl();
        vehicle.start();
        vehicle.stop();
        vehicle.fuel();
    }
}
