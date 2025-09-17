package com.xworkz.interfaceapp.projector;

import com.xworkz.interfaceapp.projector.impl.HomeProjectorImpl;

public class ProjectorRunner {
    public static void main(String[] args) {

        Projector projector = new HomeProjectorImpl();
        projector.turnOn();
        projector.turnOff();
        projector.displayContent();
    }
}
