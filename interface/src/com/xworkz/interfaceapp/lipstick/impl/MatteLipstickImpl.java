package com.xworkz.interfaceapp.lipstick.impl;

import com.xworkz.interfaceapp.lipstick.Lipstick;

public class MatteLipstickImpl implements Lipstick {
    @Override
    public void apply() {
        System.out.println("MatteLipstick is applied on lips");
    }

    @Override
    public void remove() {
        System.out.println("MatteLipstick is removed from lips");
    }

    @Override
    public void chooseShade() {
        System.out.println("Shade of MatteLipstick is chosen");
    }
}
