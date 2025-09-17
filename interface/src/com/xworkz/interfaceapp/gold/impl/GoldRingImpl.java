package com.xworkz.interfaceapp.gold.impl;

import com.xworkz.interfaceapp.gold.Gold;

public class GoldRingImpl implements Gold {
    @Override
    public void shine() {
        System.out.println("The GoldRing is shining");
    }

    @Override
    public void melt() {
        System.out.println("The GoldRing can be melted to make another ornament");
    }

    @Override
    public void wear() {
        System.out.println("Wearing the GoldRing on the finger");
    }
}
