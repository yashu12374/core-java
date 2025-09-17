package com.xworkz.interfaceapp.hairband;

import com.xworkz.interfaceapp.hairband.impl.DecorativeHairBandImpl;

public class HairBandRunner {

    public static void main(String[] args) {

        HairBand hairBand = new DecorativeHairBandImpl();
        hairBand.wear();
        hairBand.remove();
        hairBand.color();
    }
}
