package com.xworkz.interfaceapp.clock;

import com.xworkz.interfaceapp.clock.impl.DigitalClockImpl;

public class ClockRunner {

    public static void main(String[] args) {

        Clock clock = new DigitalClockImpl();
        clock.showTime();
        clock.alarm();
        clock.stop();
    }
}
