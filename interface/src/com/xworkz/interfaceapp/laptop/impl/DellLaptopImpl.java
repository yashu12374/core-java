package com.xworkz.interfaceapp.laptop.impl;

import com.xworkz.interfaceapp.laptop.Laptop;

public class DellLaptopImpl implements Laptop {
    @Override
    public void brand() {
        System.out.println("Dell Inspiron 14 Laptop Windows 11 & 13th gen Intel Core i3 ");
    }

    @Override
    public void modelName() {
        System.out.println("Inspiron");
    }

    @Override
    public void price() {
        System.out.println("41000.00");
    }
}
