package com.xworkz.interfaceapp.hairband.impl;

import com.xworkz.interfaceapp.hairband.HairBand;

public class DecorativeHairBandImpl implements HairBand {
    @Override
    public void wear() {
        System.out.println("DecorativeHairBand is worn on hair");
    }

    @Override
    public void remove() {
        System.out.println("DecorativeHairBand is removed from hair");
    }

    @Override
    public void color() {
        System.out.println("Hair Band color Black");
    }
}
