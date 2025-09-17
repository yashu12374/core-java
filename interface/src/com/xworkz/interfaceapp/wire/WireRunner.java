package com.xworkz.interfaceapp.wire;

import com.xworkz.interfaceapp.wire.impl.ElectricWireImpl;

public class WireRunner {
    public static void main(String[] args) {

        Wire wire = new ElectricWireImpl();
        wire.connect();
        wire.transmitCurrent();
        wire.disconnect();
    }
}
