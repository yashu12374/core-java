package com.xworkz.interfaceapp.washingmachine.impl;

import com.xworkz.interfaceapp.washingmachine.WashingMachine;

public class FrontLoadImpl implements WashingMachine {
    @Override
    public void start() {
        System.out.println("Front load washing machine starts with door locked");
    }

    @Override
    public void wash() {
        System.out.println("Front load machine is washing clothes with less water and detergent");
    }

    @Override
    public void stop() {
        System.out.println("Front load washing machine stops and unlocks the door");
    }
}
