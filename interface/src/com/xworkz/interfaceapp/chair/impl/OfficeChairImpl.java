package com.xworkz.interfaceapp.chair.impl;

import com.xworkz.interfaceapp.chair.Chair;

public class OfficeChairImpl implements Chair {
    @Override
    public void sit() {
        System.out.println("Sitting on the office chair comfortably");
    }

    @Override
    public void fold() {
        System.out.println("This office chair cannot fold");
    }

    @Override
    public void move() {
        System.out.println("Rolling the office chair across the room");
    }
}
