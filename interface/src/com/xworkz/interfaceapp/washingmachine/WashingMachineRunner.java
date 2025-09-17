package com.xworkz.interfaceapp.washingmachine;

import com.xworkz.interfaceapp.washingmachine.impl.FrontLoadImpl;
import com.xworkz.interfaceapp.washingmachine.impl.TopLoadImpl;

public class WashingMachineRunner {

    public static void main(String[] args) {

        WashingMachine washingMachine = new FrontLoadImpl();
        washingMachine.start();
        washingMachine.wash();
        washingMachine.stop();

        WashingMachine washingMachine1 = new TopLoadImpl();
        washingMachine1.start();
        washingMachine1.wash();
        washingMachine1.stop();
    }
}
