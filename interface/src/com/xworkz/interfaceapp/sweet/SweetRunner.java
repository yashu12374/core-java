package com.xworkz.interfaceapp.sweet;

import com.xworkz.interfaceapp.sweet.impl.MysurPackImpl;

public class SweetRunner {
    public static void main(String[] args) {
        Sweet sweet = new MysurPackImpl();
        sweet.bakeryName();
        sweet.sweetName();
        sweet.price();
    }
}
