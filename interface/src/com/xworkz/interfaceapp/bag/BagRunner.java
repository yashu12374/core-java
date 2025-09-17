package com.xworkz.interfaceapp.bag;

import com.xworkz.interfaceapp.bag.impl.LaptopBagImpl;
import com.xworkz.interfaceapp.bag.impl.TravelBagImpl;

public class BagRunner {
    public static void main(String[] args) {

        Bag bag = new LaptopBagImpl();
        bag.brand();
        bag.color();
        bag.carry();

        Bag bag1 = new TravelBagImpl();
        bag1.brand();
        bag1.color();
        bag1.carry();
    }
}
