package com.xworkz.interfaceapp.coffee.impl;

import com.xworkz.interfaceapp.coffee.Coffee;

public class BruImpl implements Coffee {
    @Override
    public void prepare() {
        System.out.println("Preparing a strong coffee");
    }

    @Override
    public void serve() {
        System.out.println("Serving coffee in small cup");
    }

    @Override
    public void drink() {
        System.out.println("Drinking the hot coffee");
    }
}
