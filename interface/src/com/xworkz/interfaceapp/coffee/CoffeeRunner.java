package com.xworkz.interfaceapp.coffee;

import com.xworkz.interfaceapp.coffee.impl.BruImpl;

public class CoffeeRunner {

    public static void main(String[] args) {

        Coffee coffee = new BruImpl();
        coffee.prepare();
        coffee.serve();
        coffee.drink();
    }
}
