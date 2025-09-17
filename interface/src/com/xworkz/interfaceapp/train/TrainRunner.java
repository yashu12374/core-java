package com.xworkz.interfaceapp.train;

import com.xworkz.interfaceapp.train.impl.PassengerTrain;

public class TrainRunner {

    public static void main(String[] args) {

        Train train = new PassengerTrain();
        train.start();
        train.stop();
        train.travel();
    }
}
