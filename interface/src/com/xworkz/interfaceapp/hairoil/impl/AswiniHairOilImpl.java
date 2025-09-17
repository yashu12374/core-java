package com.xworkz.interfaceapp.hairoil.impl;

import com.xworkz.interfaceapp.hairoil.HairOil;

public class AswiniHairOilImpl implements HairOil {
    @Override
    public void brand() {
        System.out.println("Hair oil Aswini");
    }

    @Override
    public void bottleColor() {
        System.out.println("Hair oil bottle color is pista");
    }

    @Override
    public void price() {
        System.out.println("Hair oil price 110.00");
    }
}
