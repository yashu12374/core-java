package com.xworkz.interfaceapp.honey;

import com.xworkz.interfaceapp.honey.impl.NaturalHoneyImpl;

public class HoneyRunner {

    public static void main(String[] args) {

        Honey honey = new NaturalHoneyImpl();
        honey.taste();
        honey.store();
        honey.apply();
    }
}
