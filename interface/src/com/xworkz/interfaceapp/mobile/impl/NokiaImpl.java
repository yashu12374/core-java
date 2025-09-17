package com.xworkz.interfaceapp.mobile.impl;

import com.xworkz.interfaceapp.mobile.Mobile;

public class NokiaImpl implements Mobile {
    @Override
    public void brand() {
        System.out.println("Nokia mobile is keyPad ");
    }

    @Override
    public void network() {
        System.out.println("Nokia mobile network is 2g");
    }

    @Override
    public void price() {
        System.out.println("Nokia mobile price is 1500.00");
    }
}
