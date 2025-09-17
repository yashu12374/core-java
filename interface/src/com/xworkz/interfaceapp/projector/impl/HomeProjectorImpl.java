package com.xworkz.interfaceapp.projector.impl;

import com.xworkz.interfaceapp.projector.Projector;

public class HomeProjectorImpl implements Projector {
    @Override
    public void turnOn() {
        System.out.println("HomeProjector is turned on");
    }

    @Override
    public void turnOff() {
        System.out.println("HomeProjector is turned off");
    }

    @Override
    public void displayContent() {
        System.out.println("HomeProjector is displaying content");
    }
}
