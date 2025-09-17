package com.xworkz.interfaceapp.honey.impl;

import com.xworkz.interfaceapp.honey.Honey;

public class NaturalHoneyImpl implements Honey {
    @Override
    public void taste() {
        System.out.println("Tasting the sweet NaturalHoney");
    }

    @Override
    public void store() {
        System.out.println("Storing NaturalHoney in a glass jar");
    }

    @Override
    public void apply() {
        System.out.println("Applying NaturalHoney for skincare");
    }
}
