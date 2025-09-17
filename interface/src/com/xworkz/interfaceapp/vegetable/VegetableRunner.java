package com.xworkz.interfaceapp.vegetable;

import com.xworkz.interfaceapp.vegetable.impl.CarrotImpl;
import com.xworkz.interfaceapp.vegetable.impl.TomatoImpl;

public class VegetableRunner {
    public static void main(String[] args) {

        Vegetable vegetable = new CarrotImpl();
        vegetable.fresh();
        vegetable.grow();
        vegetable.cook();

        Vegetable vegetable1 = new TomatoImpl();
        vegetable1.fresh();
        vegetable1.grow();
        vegetable1.cook();
    }
}
