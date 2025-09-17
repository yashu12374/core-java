package com.xworkz.interfaceapp.facewash.impl;

import com.xworkz.interfaceapp.facewash.FaceWash;

public class HimalayaImpl implements FaceWash {
    @Override
    public void brand() {
        System.out.println("Himalaya FaceWash Brand");
    }

    @Override
    public void weight() {
        System.out.println("Himalaya faceWash 50g");
    }

    @Override
    public void price() {
        System.out.println("Himalaya faceWash 90.00 ");
    }
}
