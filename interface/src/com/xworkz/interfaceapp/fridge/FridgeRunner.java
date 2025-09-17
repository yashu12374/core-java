package com.xworkz.interfaceapp.fridge;

import com.xworkz.interfaceapp.fridge.impl.DoubleDoorFridgeImpl;
import com.xworkz.interfaceapp.fridge.impl.MiniFridgeImpl;

public class FridgeRunner {
    public static void main(String[] args) {

        Fridge fridge = new DoubleDoorFridgeImpl();
        fridge.brand();
        fridge.color();
        fridge.price();

        Fridge fridge1 = new MiniFridgeImpl();
        fridge1.brand();
        fridge1.color();
        fridge1.price();
    }
}
