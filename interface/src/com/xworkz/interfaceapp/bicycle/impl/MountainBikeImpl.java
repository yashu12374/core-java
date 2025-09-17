package com.xworkz.interfaceapp.bicycle.impl;

import com.xworkz.interfaceapp.bicycle.Bicycle;

public class MountainBikeImpl implements Bicycle {
    @Override
    public void pedal() {
        System.out.println("Pedaling the mountain bike on rough terrain");
    }

    @Override
    public void brake() {
        System.out.println("Applying strong brakes on mountain bike");
    }

    @Override
    public void ringBell() {
        System.out.println("Ringing mountain bike bell");
    }
}
