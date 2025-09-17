package com.xworkz.interfaceapp.watch.impl;

import com.xworkz.interfaceapp.watch.Watch;

public class TitanWatchImpl implements Watch {
    @Override
    public void brand() {
        System.out.println("Titan watch");
    }

    @Override
    public void color() {
        System.out.println("Silver color Chain");
    }

    @Override
    public void price() {
        System.out.println("Watch price 25000.00");
    }
}
