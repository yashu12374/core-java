package com.xworkz.interfaceapp.bus;

import com.xworkz.interfaceapp.bus.impl.CityBusImpl;

public class BusRunner {

    public static void main(String[] args) {

        Bus bus = new CityBusImpl();
        bus.start();
        bus.stop();
        bus.pickPassengers();
    }
}
