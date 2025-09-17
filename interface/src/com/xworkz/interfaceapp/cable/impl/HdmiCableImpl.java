package com.xworkz.interfaceapp.cable.impl;

import com.xworkz.interfaceapp.cable.Cable;

public class HdmiCableImpl implements Cable {
    @Override
    public void connect() {
        System.out.println("HDMI cable is connected");
    }

    @Override
    public void disconnect() {
        System.out.println("HDMI Cable is disconnected");
    }

    @Override
    public void testVoltage() {
        System.out.println("HDMI Cable voltage is tested");
    }
}
