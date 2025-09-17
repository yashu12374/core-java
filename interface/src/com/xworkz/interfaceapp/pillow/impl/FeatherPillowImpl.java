package com.xworkz.interfaceapp.pillow.impl;

import com.xworkz.interfaceapp.pillow.Pillow;

public class FeatherPillowImpl implements Pillow {
    @Override
    public void fluff() {
        System.out.println("FeatherPillow is fluffed for comfort");

    }

    @Override
    public void sleepOn() {
        System.out.println("Sleeping on the Feather Pillow");
    }

    @Override
    public void wash() {
        System.out.println("FeatherPillow is washed carefully");
    }
}
