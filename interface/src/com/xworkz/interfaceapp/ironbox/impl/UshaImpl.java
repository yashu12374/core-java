package com.xworkz.interfaceapp.ironbox.impl;

import com.xworkz.interfaceapp.ironbox.IronBox;

public class UshaImpl implements IronBox {
    @Override
    public void brand() {
        System.out.println("Iron box brand Usha");
    }

    @Override
    public void color() {
        System.out.println("Iron box color White");
    }

    @Override
    public void price() {
        System.out.println("Usha Iron box price 1200.00");
    }
}
