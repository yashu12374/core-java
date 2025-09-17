package com.xworkz.interfaceapp.state.impl;

import com.xworkz.interfaceapp.state.State;

public class Karnataka implements State {
    @Override
    public void stateName() {
        System.out.println("State name is Karnataka");
    }

    @Override
    public void cmName() {
        System.out.println("Cm name Siddaramaiah");
    }

    @Override
    public void festival() {
        System.out.println("Festival Dasara");
    }
}
