package com.xworkz.interfaceapp.hairoil;

import com.xworkz.interfaceapp.hairoil.impl.AswiniHairOilImpl;

public class HairOilRunner {

    public static void main(String[] args) {

        HairOil hairOil = new AswiniHairOilImpl();
        hairOil.brand();
        hairOil.bottleColor();
        hairOil.price();
    }
}
