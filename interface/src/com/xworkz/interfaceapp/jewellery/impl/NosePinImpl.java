package com.xworkz.interfaceapp.jewellery.impl;

import com.xworkz.interfaceapp.jewellery.Jewellery;

public class NosePinImpl implements Jewellery {
    @Override
    public void type() {
        System.out.println("Jewellery type Nose Pin");
    }

    @Override
    public void weight() {
        System.out.println("Nose Pin weight 2g");
    }

    @Override
    public void price() {
        System.out.println("Nose pin Price 1020.00");
    }
}
