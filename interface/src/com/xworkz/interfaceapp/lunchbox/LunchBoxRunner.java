package com.xworkz.interfaceapp.lunchbox;

import com.xworkz.interfaceapp.lunchbox.impl.SteelLunchBoxImpl;

public class LunchBoxRunner {

    public static void main(String[] args) {

        LunchBox lunchBox = new SteelLunchBoxImpl();
        lunchBox.packFood();
        lunchBox.openBox();
        lunchBox.cleanBox();
    }
}
