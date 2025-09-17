package com.xworkz.interfaceapp.juice.impl;

import com.xworkz.interfaceapp.juice.Juice;

public class MangoJuiceImpl implements Juice {
    @Override
    public void color() {
        System.out.println("Juice Color is Orange");
    }

    @Override
    public void flavour() {
        System.out.println("Juice mango");
    }

    @Override
    public void price() {
        System.out.println("Price is 90.00");
    }
}
