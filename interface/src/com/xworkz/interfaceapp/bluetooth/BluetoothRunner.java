package com.xworkz.interfaceapp.bluetooth;

import com.xworkz.interfaceapp.bluetooth.impl.HeadSetImpl;

public class BluetoothRunner {
    public static void main(String[] args) {

        Bluetooth bluetooth = new HeadSetImpl();
        bluetooth.connect();
        bluetooth.disconnect();
        bluetooth.transferData();
    }
}
