package com.xworkz.interfaceapp.bus.impl;

import com.xworkz.interfaceapp.bus.Bus;

public class CityBusImpl implements Bus {
    @Override
    public void start() {
        System.out.println("CityBus is starting its route");
    }

    @Override
    public void stop() {
        System.out.println("CityBus has stopped at a bus stop");
    }

    @Override
    public void pickPassengers() {
        System.out.println("CityBus is picking up passengers");
    }
}
