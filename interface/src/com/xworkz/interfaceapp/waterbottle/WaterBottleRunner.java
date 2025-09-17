package com.xworkz.interfaceapp.waterbottle;

import com.xworkz.interfaceapp.waterbottle.impl.PlasticBottleImpl;
import com.xworkz.interfaceapp.waterbottle.impl.SteelBottleImpl;

public class WaterBottleRunner {
    public static void main(String[] args) {

        WaterBottle waterBottle = new PlasticBottleImpl();
        waterBottle.brand();
        waterBottle.color();
        waterBottle.price();

        WaterBottle waterBottle1 = new SteelBottleImpl();
        waterBottle1.brand();
        waterBottle1.color();
        waterBottle1.price();
    }
}
