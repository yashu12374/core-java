package com.xworkz.interfaceapp.bluetooth.impl;

import com.xworkz.interfaceapp.bluetooth.Bluetooth;

public class HeadSetImpl implements Bluetooth {
    @Override
    public void connect() {
        System.out.println("Headset is connected via Bluetooth");
    }

    @Override
    public void disconnect() {
        System.out.println("Headset is disconnected from Bluetooth");
    }

    @Override
    public void transferData() {
        System.out.println("Data is being transferred via Bluetooth");
    }
}
