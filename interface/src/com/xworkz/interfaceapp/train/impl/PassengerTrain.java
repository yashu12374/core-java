package com.xworkz.interfaceapp.train.impl;

import com.xworkz.interfaceapp.train.Train;

public class PassengerTrain implements Train {
    @Override
    public void start() {
        System.out.println("PassengerTrain is starting from the station");
    }

    @Override
    public void stop() {
        System.out.println("PassengerTrain is stopping at the platform");
    }

    @Override
    public void travel() {
        System.out.println("PassengerTrain is traveling between cities");
    }
}
