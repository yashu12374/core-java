package com.xworkz.interfaceapp.laptop.impl;

import com.xworkz.interfaceapp.laptop.Laptop;

public class HPLaptopImpl implements Laptop {
    @Override
    public void brand() {
        System.out.println("HP 240R G9 Intel Core i3 13th Gen 1315u");
    }

    @Override
    public void modelName() {
        System.out.println("HP 240R");
    }

    @Override
    public void price() {
        System.out.println("Price is 35000.00");
    }
}
