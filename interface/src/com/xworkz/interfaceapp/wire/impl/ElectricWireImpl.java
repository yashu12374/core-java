package com.xworkz.interfaceapp.wire.impl;

import com.xworkz.interfaceapp.wire.Wire;

public class ElectricWireImpl implements Wire {
    @Override
    public void connect() {
        System.out.println("ElectricWire is connected");
    }

    @Override
    public void transmitCurrent() {
        System.out.println("ElectricWire is transmitting electric current");
    }

    @Override
    public void disconnect() {
        System.out.println("ElectricWire is disconnected ");
    }
}
