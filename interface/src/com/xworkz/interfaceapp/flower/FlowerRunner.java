package com.xworkz.interfaceapp.flower;

import com.xworkz.interfaceapp.flower.impl.RoseImpl;

public class FlowerRunner {

    public static void main(String[] args) {

        Flower flower = new RoseImpl();
        flower.fragrance();
        flower.bloom();
        flower.wither();
    }
}
