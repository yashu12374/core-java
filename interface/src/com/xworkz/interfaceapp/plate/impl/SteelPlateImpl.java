package com.xworkz.interfaceapp.plate.impl;

import com.xworkz.interfaceapp.plate.Plate;

public class SteelPlateImpl implements Plate {
    @Override
    public void serveFood() {
        System.out.println("Serving food on a SteelPlate");
    }

    @Override
    public void wash() {
        System.out.println("Washing the SteelPlate with soap and water");
    }

    @Override
    public void store() {
        System.out.println("Storing the SteelPlate in the kitchen shelf");
    }
}
