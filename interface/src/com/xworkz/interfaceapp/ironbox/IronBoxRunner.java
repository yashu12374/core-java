package com.xworkz.interfaceapp.ironbox;

import com.xworkz.interfaceapp.ironbox.impl.UshaImpl;

public class IronBoxRunner {
    public static void main(String[] args) {

        IronBox ironBox = new UshaImpl();
        ironBox.brand();
        ironBox.color();
        ironBox.price();
    }
}
