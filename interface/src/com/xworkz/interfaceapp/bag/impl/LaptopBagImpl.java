package com.xworkz.interfaceapp.bag.impl;

import com.xworkz.interfaceapp.bag.Bag;

public class LaptopBagImpl implements Bag {
    @Override
    public void brand() {
        System.out.println("Laptop bag brand is hp");
    }

    @Override
    public void color() {
        System.out.println("Black color");
    }

    @Override
    public void carry() {
        System.out.println("Carry laptop");
    }
}
