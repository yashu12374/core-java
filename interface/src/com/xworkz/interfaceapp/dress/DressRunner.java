package com.xworkz.interfaceapp.dress;

import com.xworkz.interfaceapp.dress.impl.KurtiImpl;

public class DressRunner {

    public static void main(String[] args) {

        Dress dress = new KurtiImpl();
        dress.brand();
        dress.color();
        dress.price();
    }
}
