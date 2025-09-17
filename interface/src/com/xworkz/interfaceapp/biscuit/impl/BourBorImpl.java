package com.xworkz.interfaceapp.biscuit.impl;

import com.xworkz.interfaceapp.biscuit.Biscuit;

public class BourBorImpl implements Biscuit {
    @Override
    public void biscuitName() {
        System.out.println("Biscuit name BourBor");
    }

    @Override
    public void price() {
        System.out.println("Biscuit price 10.00");
    }

    @Override
    public void weight() {
        System.out.println("Biscuit weight is 25g");
    }
}
