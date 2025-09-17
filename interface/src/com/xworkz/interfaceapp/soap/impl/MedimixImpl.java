package com.xworkz.interfaceapp.soap.impl;

import com.xworkz.interfaceapp.soap.Soap;

public class MedimixImpl implements Soap {
    @Override
    public void brand() {
        System.out.println("Brand MediMix Soap");
    }

    @Override
    public void weight() {
        System.out.println("Medimix soap 75g");
    }

    @Override
    public void price() {
        System.out.println("Medimix soap price 42.00");
    }
}
