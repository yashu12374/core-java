package com.xworkz.interfaceapp.pillow;

import com.xworkz.interfaceapp.pillow.impl.FeatherPillowImpl;

public class PillowRunner {

    public static void main(String[] args) {

        Pillow pillow = new FeatherPillowImpl();
        pillow.fluff();
        pillow.sleepOn();
        pillow.wash();
    }
}
