package com.xworkz.interfaceapp.plate;

import com.xworkz.interfaceapp.plate.impl.SteelPlateImpl;

public class PlateRunner {
    public static void main(String[] args) {
        Plate plate = new SteelPlateImpl();
        plate.serveFood();
        plate.wash();
        plate.store();
    }
}
