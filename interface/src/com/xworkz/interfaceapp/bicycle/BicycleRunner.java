package com.xworkz.interfaceapp.bicycle;

import com.xworkz.interfaceapp.bicycle.impl.MountainBikeImpl;

public class BicycleRunner {
    public static void main(String[] args) {

        Bicycle bicycle = new MountainBikeImpl();
        bicycle.pedal();
        bicycle.brake();
        bicycle.ringBell();
    }
}
