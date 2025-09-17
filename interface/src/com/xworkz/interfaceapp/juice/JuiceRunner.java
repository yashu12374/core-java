package com.xworkz.interfaceapp.juice;

import com.xworkz.interfaceapp.juice.impl.MangoJuiceImpl;

public class JuiceRunner {

    public static void main(String[] args) {

        Juice juice = new MangoJuiceImpl();
        juice.color();
        juice.flavour();
        juice.price();
    }
}
