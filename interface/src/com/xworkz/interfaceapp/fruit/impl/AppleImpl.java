package com.xworkz.interfaceapp.fruit.impl;

import com.xworkz.interfaceapp.fruit.Fruit;

public class AppleImpl implements Fruit {
    @Override
    public void fruitName() {
        System.out.println("Fruit name is Apple");
    }

    @Override
    public void weight() {
        System.out.println("Apple per kg");
    }

    @Override
    public void price() {
        System.out.println("Apple 1kg price 160.00");
    }
}
