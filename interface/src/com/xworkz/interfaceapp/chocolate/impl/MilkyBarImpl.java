package com.xworkz.interfaceapp.chocolate.impl;

import com.xworkz.interfaceapp.chocolate.Chocolate;

public class MilkyBarImpl implements Chocolate {
    @Override
    public void name() {
        System.out.println("MilkyBar Chocolate");
    }

    @Override
    public void flavour() {
        System.out.println("Milk");
    }

    @Override
    public void price() {
        System.out.println("price is 20.00");
    }
}
