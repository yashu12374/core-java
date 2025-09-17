package com.xworkz.interfaceapp.cable;

import com.xworkz.interfaceapp.cable.impl.HdmiCableImpl;

public class CableRunner {

    public static void main(String[] args) {

        Cable cable = new HdmiCableImpl();
        cable.connect();
        cable.disconnect();
        cable.testVoltage();
    }
}
