package com.xworkz.interfaceapp.pen.impl;

import com.xworkz.interfaceapp.pen.Pen;

public class BallPenImpl implements Pen {
    @Override
    public void write() {
        System.out.println("Writing smooth with a ball pen");
    }

    @Override
    public void refill() {
        System.out.println("Replacing the ink refill ball pen");
    }

    @Override
    public void color() {
        System.out.println("Blue color");
    }
}
