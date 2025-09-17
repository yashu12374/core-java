package com.xworkz.interfaceapp.pipe.impl;

import com.xworkz.interfaceapp.pipe.Pipe;

public class WaterPipeImpl implements Pipe {
    @Override
    public void connect() {
        System.out.println("WaterPipe is connected to the tap");
    }

    @Override
    public void carryWater() {
        System.out.println("WaterPipe is carrying water");
    }

    @Override
    public void disconnect() {
        System.out.println("WaterPipe is disconnected");
    }
}
