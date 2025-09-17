package com.xworkz.interfaceapp.clock.impl;

import com.xworkz.interfaceapp.clock.Clock;

public class DigitalClockImpl implements Clock {
    @Override
    public void showTime() {
        System.out.println("Digital clock displays 3:45");
    }

    @Override
    public void alarm() {
        System.out.println("Digital clock alarm ring at set time");
    }

    @Override
    public void stop() {
        System.out.println("Digital clock alarm stopped");
    }
}
