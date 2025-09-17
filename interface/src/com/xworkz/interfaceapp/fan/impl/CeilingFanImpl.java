package com.xworkz.interfaceapp.fan.impl;

import com.xworkz.interfaceapp.fan.Fan;

public class CeilingFanImpl implements Fan {
    @Override
    public void switchOn() {
        System.out.println("Ceiling fan is switched on");
    }

    @Override
    public void changeSpeed() {
        System.out.println("Ceiling fan speed is controlled using regulator");
    }

    @Override
    public void switchOff() {
        System.out.println("Ceiling fan is switched off");
    }
}
