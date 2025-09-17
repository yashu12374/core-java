package com.xworkz.interfaceapp.shirt.impl;

import com.xworkz.interfaceapp.shirt.Shirt;

public class CasualShirtImpl implements Shirt {
    @Override
    public void wear() {
        System.out.println("Waring casual shirt for daily outings");
    }

    @Override
    public void wash() {
        System.out.println("Washing casual shirt with normal detergent");
    }

    @Override
    public void iron() {
        System.out.println("Ironing casual shirt before wearing");
    }
}
