package com.xworkz.interfaceapp.washingmachine.impl;

import com.xworkz.interfaceapp.washingmachine.WashingMachine;

public class TopLoadImpl implements WashingMachine {
    @Override
    public void start() {
        System.out.println("Top load washing machine starts with lid closed");
    }

    @Override
    public void wash() {
        System.out.println("Top load machine is washing clothes with strong spinning action");
    }

    @Override
    public void stop() {
        System.out.println("Top load washing machine stops");

    }
}
