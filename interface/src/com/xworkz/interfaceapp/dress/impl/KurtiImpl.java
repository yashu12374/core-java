package com.xworkz.interfaceapp.dress.impl;

import com.xworkz.interfaceapp.dress.Dress;

public class KurtiImpl implements Dress {
    @Override
    public void brand() {
        System.out.println("Kurti set Dress brand");
    }

    @Override
    public void color() {
        System.out.println("Kurti color blue");
    }

    @Override
    public void price() {
        System.out.println("Kurti price 800.00");
    }
}
