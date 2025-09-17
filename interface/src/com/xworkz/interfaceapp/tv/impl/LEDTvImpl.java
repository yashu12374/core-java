package com.xworkz.interfaceapp.tv.impl;

import com.xworkz.interfaceapp.tv.Tv;

public class LEDTvImpl implements Tv {
    @Override
    public void powerOn() {
        System.out.println("LED tv is switching on with bright display");
    }

    @Override
    public void changeChannel() {
        System.out.println("Changing channels using a remote control");
    }

    @Override
    public void powerOff() {
        System.out.println("LED tv is turning off completely");
    }
}
