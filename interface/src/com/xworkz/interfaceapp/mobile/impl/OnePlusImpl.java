package com.xworkz.interfaceapp.mobile.impl;

import com.xworkz.interfaceapp.mobile.Mobile;

public class OnePlusImpl implements Mobile {
    @Override
    public void brand() {
        System.out.println("OnePlus mobile is screen tech mobile");
    }

    @Override
    public void network() {
        System.out.println("OnePlus mobile network is 2g,3g,4g,5g");
    }

    @Override
    public void price() {
        System.out.println("Price is 22000.00");

    }
}
