package com.xworkz.interfaceapp.fan.impl;

import com.xworkz.interfaceapp.fan.Fan;

public class TableFan implements Fan {
    @Override
    public void switchOn() {
        System.out.println("Table fan is switched on");
    }

    @Override
    public void changeSpeed() {
        System.out.println("Table fan speed is adjusted using a 3 step");
    }

    @Override
    public void switchOff() {
        System.out.println("Table fan is switched off");
    }
}
