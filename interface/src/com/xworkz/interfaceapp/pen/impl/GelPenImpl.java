package com.xworkz.interfaceapp.pen.impl;

import com.xworkz.interfaceapp.pen.Pen;

public class GelPenImpl implements Pen {
    @Override
    public void write() {
        System.out.println("Writing stylish with a gen pen");
    }

    @Override
    public void refill() {
        System.out.println("Refilling gel ink");
    }

    @Override
    public void color() {
        System.out.println("Black color");

    }
}
