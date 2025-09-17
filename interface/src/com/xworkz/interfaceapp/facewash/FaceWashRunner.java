package com.xworkz.interfaceapp.facewash;

import com.xworkz.interfaceapp.facewash.impl.HimalayaImpl;

public class FaceWashRunner {

    public static void main(String[] args) {

        FaceWash faceWash = new HimalayaImpl();
        faceWash.brand();
        faceWash.weight();
        faceWash.price();
    }
}
