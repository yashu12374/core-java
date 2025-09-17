package com.xworkz.interfaceapp.chocolate;

import com.xworkz.interfaceapp.chocolate.impl.MilkyBarImpl;

public class ChocolateRunner {

    public static void main(String[] args) {

        Chocolate chocolate = new MilkyBarImpl();
        chocolate.name();
        chocolate.flavour();
        chocolate.price();
    }
}
