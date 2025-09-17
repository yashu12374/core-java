package com.xworkz.interfaceapp.glass.impl;

import com.xworkz.interfaceapp.glass.Glass;

public class JuiceGlassImpl implements Glass {
    @Override
    public void type() {
        System.out.println("Juice glass type");
    }

    @Override
    public void color() {
        System.out.println("Juice glass color is white");
    }

    @Override
    public void price() {
        System.out.println("Juice glass price 100.00");
    }
}
