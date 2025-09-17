package com.xworkz.interfaceapp.tv.impl;

import com.xworkz.interfaceapp.tv.Tv;

public class SmartTvImpl implements Tv {
    @Override
    public void powerOn() {
        System.out.println("Smart Tv is starting android os");
    }

    @Override
    public void changeChannel() {
        System.out.println("Changing channels using voice commands ");
    }

    @Override
    public void powerOff() {
        System.out.println("Smart tv shutting down and saving setting");
    }
}
